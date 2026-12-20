# Локал шалгалтын баримт

- `versions.txt`: Java болон Maven хувилбарын бодит гаралт.
- `mvn-verify-start.txt`: origin/main starter-ийн бүтэн шалгалт; Checkstyle 0, 4 тест, JaCoCo амжилттай.
- `mvn-verify-pr1.txt`: multiply/divide-ийн бүтэн шалгалт; Checkstyle 0, 13 тест, JaCoCo амжилттай.
- `mvn-verify-review.txt`: AI review-ийн дараах хоёр BVA тесттэй бүтэн шалгалт; Checkstyle 0, 15 тест, JaCoCo амжилттай.
- `direct-push-rejected.txt`: main хамгаалалт шууд push-ийг GH006 алдаагаар татгалзсан бодит гаралт.
- `mvn-verify-start-blocked.txt`: сүлжээний эрх авахаас өмнөх DNS алдааны түүхэн гаралт.
- `starter-tests-coverage-only.txt`, `pr1-tests-coverage-only.txt`: өмнөх хэсэгчилсэн шалгалтын түүхэн гаралт.

Бүтэн шалгалтуудад төслийн Checkstyle, Surefire, JaCoCo тохиргоог өөрчлөөгүй.
Starter-ийг origin/main-аас тусдаа түр хавтаст хуулж шалгасан.
PR #1-ийн одоогийн эх кодыг үндсэн ажлын хавтаст дараах командаар шалгасан:

```bash
mvn -B -o -Dmaven.repo.local=/tmp/lab15-maven-repository clean verify
```

Локал амжилт нь PR-ийн GitHub Actions болон хүний review-ийн оронд тооцогдохгүй.

## Хэсэг 4 — percent үйлдлийн CI туршилт

- `pr2-1-checkstyle.txt`: 6 Checkstyle зөрчил; validate шатанд BUILD FAILURE.
- `pr2-2-coverage.txt`: Checkstyle 0, 15 тест амжилттай; шугамын хамралт 0.70 < 0.80 тул BUILD FAILURE.
- `pr2-3-green.txt`: Checkstyle 0, 19 тест амжилттай, JaCoCo босго давсан; BUILD SUCCESS.

Эдгээр нь үндсэн төслийн бүтэн `clean verify` командын бодит гаралт.
Файлын pr2 нэр нь удирдамжийн хоёр дахь функциональ PR-ыг заана;
GitHub дээр percent туршилт PR #3-т хадгалагдана.
