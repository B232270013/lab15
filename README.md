# Лаб 15 — Git workflow, PR review, CI

Овог нэр: **Б.Мөнгөншагай**

Оюутны код: **B232270013**

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

Maven төсөл: энгийн тооны машин + гурван хаалгатай CI.

## CI-ийн хаалганууд (`mvn -B verify`)

1. **Checkstyle** — кодын хэв маяг (`checkstyle.xml`), зөрчил байвал шууд улаан
2. **Surefire** — нэгжийн тестүүд, нэг ч тест унавал улаан
3. **JaCoCo** — шугамын хамралт **80%-иас доош** бол улаан

## Локал ажиллуулах

```bash
mvn verify
```

## Ажлын урсгал

Шууд `main`-д push хийхгүй! Feature branch -> PR -> review -> CI ногоон -> merge.
Дэлгэрэнгүйг лабораторийн удирдамжаас харна уу.

## Review

PR бүрийг `review-checklist.md`-ээр шалгана.

## Ажлын орчны хувилбар

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.10.2 (61b8bc355f4c4325463c22aa9afe4e7811a290f8)
Maven home: /usr/share/java/maven
Java version: 17.0.21.1, vendor: Arch Linux, runtime: /usr/lib/jvm/java-17-openjdk
Default locale: en, platform encoding: UTF-8, time zone: Asia/Ulaanbaatar
OS name: "linux", version: "6.18.68-1-lts", arch: "amd64", family: "unix"
```

## Эхний шалгалт

`results/mvn-verify-start.txt`: starter-ийг `origin/main`-аас тусдаа түр хавтаст
хуулж, Checkstyle-ийг хасалгүй `clean verify` ажиллуулсан. 4 тест амжилттай,
Checkstyle 0 зөрчилтэй, JaCoCo-ийн 80% босго давсан (`BUILD SUCCESS`).
Өмнөх DNS алдааны гаралт `results/mvn-verify-start-blocked.txt`-д хэвээр хадгалагдсан.

## Хэсэг 1 — main хамгаалалт

Репозиторий: https://github.com/B232270013/lab15 (public).
Main дээр PR шаардлагатай; `build` status check заавал амжилттай байх,
branch шинэчлэгдсэн байх шаардлагатай. Хамгаалалт админд мөн үйлчилнэ.
Force push болон branch устгахыг зөвшөөрөөгүй. Required approvals одоогоор 0;
ганцаарчилсан хувилбарт автор өөрийн PR-ыг approve хийж чаддаггүй.

Шууд push шалгахдаа `origin/main`-ийн tree-тэй ижил, нэмэлт түр commit
үүсгэж main руу push оролдсон. Ажлын branch болон локал өөрчлөлтийг буцаагаагүй.
`results/direct-push-rejected.txt` дахь бодит татгалзал:

```text
remote: error: GH006: Protected branch update failed for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## Хэсэг 2 — multiply, divide

`multiply` нь бүхэл тооны үржвэрийг, `divide` нь тэг рүү тасалсан бүхэл хуваалтыг
буцаана. Тэг хуваарьт `IllegalArgumentException` шиднэ. Java-ийн `int`
overflow дүрэм үйлчилнэ. Эерэг, сөрөг, тэг, таслагдах хуваалт, хязгаарын утга,
тэгт хуваах алдааны замыг нийт 13 тестээр шалгасан.

`results/mvn-verify-pr1.txt`: Checkstyle 0 зөрчил, Tests run: 13,
Failures: 0, Errors: 0, Skipped: 0; `All coverage checks have been met`,
`BUILD SUCCESS`. Бүтэн шалгалтад гурван plugin бүгд ажилласан.
Percent үйлдлийн улаан → ногоон CI туршилт Хэсэг 4-т хийгдэнэ.

## Хэсэг 3 — review

[PR #1](https://github.com/B232270013/lab15/pull/1)-ийг checklist-ийн зургаан
чиглэлээр AI шалгасан. Бүрэн гаралт `review-ai.md`-д хадгалагдсан.
Функциональ алдаа батлагдаагүй; BVA тестийн хоёр дутуу тохиолдол илэрсэн.
[AI-ийн inline review](https://github.com/B232270013/lab15/pull/1#pullrequestreview-6429351824)
PR дээр нийтлэгдсэн. Нэмсэн хоёр тесттэй локал бүтэн шалгалт амжилттай:
Checkstyle 0 зөрчил, 15 тест, JaCoCo босго давсан
(`results/mvn-verify-review.txt`).

| Олдвор | Checklist-ийн чиглэл | Бэлдсэн засвар / авторын шийдвэр |
| --- | --- | --- |
| multiply-ийн int overflow тестгүй | Tests / Correctness | MAX_VALUE * 2 болон MIN_VALUE * -1 тест нэмсэн; автор зөвшөөрсөн, тестээр зассан. |
| divide(MIN_VALUE, -1) тестгүй | Tests / Correctness | Java int overflow-ийн үр дүнг шалгах тест нэмсэн; автор зөвшөөрсөн, тестээр зассан. |

Автор AI-ийн хоёр саналыг чатад зөвшөөрсөн. Засвар болон review тайлангийн
commit нь `67ec5c8` — `heseg 3`.

PR #1 нь 2026-12-20-ны 17:26:20 (Asia/Ulaanbaatar)-д merge болсон.
Merge commit: `98f11c2` — `Merge pull request #1 from B232270013/feature/multiply-divide`.
PR #1-ийн хүний inline review merge-ээс өмнө хийгдээгүй тул уг PR дээр
удирдамжийн review → merge дараалал хангагдаагүй.

Тайлангийн шинэчлэлтийг [PR #2](https://github.com/B232270013/lab15/pull/2)-оор
нээсэн. Commit: `44b3635` — `heseg 3`. Автор `B232270013` нь
2026-12-20-ны 17:36:35 (Asia/Ulaanbaatar)-д гурван inline сэтгэгдэлтэй
өөрийн review-г `Comment` хэлбэрээр нийтэлсэн.

| Хүний review-ийн олдвор | Checklist-ийн чиглэл | Бэлдсэн засвар |
| --- | --- | --- |
| Merge-ийн мэдээлэл Хэсэг 2-т орсон | Readability / Process | Merge болсон огноо, commit-ийг Хэсэг 3 руу шилжүүлсэн. |
| Inline сэтгэгдлийн төлөвийг тодруулах | Process | PR #1-ийн merge-ээс өмнөх төлөв болон PR #2-ын шинэ review-г огноотой нь тэмдэглэсэн. |
| Commit-ийн нэр дутуу | Process | Тестийн засвар, тайлангийн commit болон merge commit-ийн нэрүүдийг нэмсэн. |

Хүний review-ийн сэтгэгдлүүд:
[байрлал](https://github.com/B232270013/lab15/pull/2#discussion_r4992317825),
[inline сэтгэгдэл](https://github.com/B232270013/lab15/pull/2#discussion_r4992319465),
[commit-ийн нэр](https://github.com/B232270013/lab15/pull/2#discussion_r4992320866).
PR #2 нь 2026-12-20-ны 17:40:39 (Asia/Ulaanbaatar)-д merge болсон
(merge commit: `5053a9d`). Хэсэг 4-ийн percent туршилт PR #3-т хадгалагдана.

## Хэсэг 4 — улаан → ногоон CI

[PR #3](https://github.com/B232270013/lab15/pull/3) нь удирдамжийн PR #2-ын
percent туршилт юм. Тайлангийн нэмэлт PR #2 орсон тул дугаар өөр болсон.
`percentOf(a, b)` нь `a * 100.0 / b` тооцоолж, `b == 0` үед `0.0` буцаана.
Үндсэн дөрвөн үйлдлийн int гэрээ хэвээр; percentOf double тооцоололтой.

| Үе шат | Commit | Локал үр дүн | GitHub нотолгоо |
| --- | --- | --- | --- |
| Зориуд муу хэв маяг | `98f588a` — `heseg 4 checkstyle` | Checkstyle 6 зөрчил | [Улаан CI](https://github.com/B232270013/lab15/actions/runs/50610242539) |
| Зөвхөн хэв маягийн засвар | `f2e38f4` — `heseg 4 coverage` | Checkstyle 0; 15 тест амжилттай; хамралт 70% | [Улаан CI](https://github.com/B232270013/lab15/actions/runs/50616530011) |
| Percent-ийн тестүүд | Дөрвөн тест нэмсэн хувилбар | Checkstyle 0; 19 тест; LINE 10/10; BRANCH 4/4; BUILD SUCCESS | [PR-ийн Checks](https://github.com/B232270013/lab15/pull/3/checks) |

Эхний build-ийн гол мөр:

```text
You have 6 Checkstyle violations.
```

MethodName нэг, NeedBraces нэг, WhitespaceAround дөрвөн зөрчил гарсан.
Хоёр дахь build-ийн гол мөр:

```text
lines covered ratio is 0.70, but expected minimum is 0.80
```

Checkstyle validate шатанд ажилладаг тул эхний build нь test болон verify
шатанд хүрээгүй; иймээс эхний логт JaCoCo ажиллаагүй. Хэв маягийг зассаны
дараа 15 тест бүгд амжилттай боловч шинэ percentOf-ийн гурван мөр тестгүй
байсан тул JaCoCo verify шатанд build-ийг зогсоосон. Эцсийн дөрвөн тест нь
бутархай хувь, 100%-аас их хувь, тэг хуваарь, сөрөг тоо, тэг хүртвэр,
int-ийн хязгаарын утгуудыг хамарсан. Бодит гаралтууд
`results/pr2-1-checkstyle.txt`, `results/pr2-2-coverage.txt`,
`results/pr2-3-green.txt`-д хадгалагдсан.

## Дүгнэлт

Review нь ногоон CI-тай кодод ч int overflow-ийн гэрээг хамгаалах тест дутууг илрүүлсэн.
Шугамын хамралт дангаараа хязгаарын бүх утгыг шалгасан гэсэн баталгаа биш байв.
Хүний review нь merge мэдээллийн байрлал, inline сэтгэгдлийн төлөв, commit-ийн нэрийг тодруулах шаардлагыг илрүүлсэн.
Checkstyle зургаан хэв маягийн зөрчлийг build-ийн эхний шатанд автоматаар барьсан.
JaCoCo нь 15 тест бүгд амжилттай байсан ч тестгүй нэмэгдсэн кодоос болж хамралт буурсныг барьсан.
Өөрчлөлтийг гурван жижиг commit-д хувааснаар аль засвар ямар хаалгад нөлөөлснийг Checks түүхээс ялгаж харах боломжтой болсон.
PR #1-ийг хүний review-ээс өмнө merge хийсэн алдаа нь review → ногоон CI → merge дарааллыг баримтлах шаардлагыг харуулсан.
