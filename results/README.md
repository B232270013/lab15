# Локал шалгалтын баримт

- `versions.txt`: Java болон Maven хувилбарын бодит гаралт.
- `mvn-verify-start-blocked.txt`: starter-ийн бүтэн build Checkstyle plugin татах боломжгүйгээс зогссон гаралт. Энэ нь даалгаврын зориудын улаан Checkstyle туршилт биш.
- `starter-tests-coverage-only.txt`: starter-ийн 4 тест, JaCoCo шалгалт амжилттай.
- `pr1-tests-coverage-only.txt`: multiply/divide нэмсний дараах 13 тест амжилттай; JaCoCo LINE 7/7, BRANCH 2/2.

Тест ба хамралтыг шалгахдаа төслийн хуулбарыг `/tmp/lab15-validation` дотор үүсгэж,
зөвхөн тэр хуулбарын pom.xml-ээс maven-checkstyle-plugin-ийг хассан.
Үндсэн төслийн pom.xml болон CI-ийн гурван хаалга хэвээрээ.
Тестүүдийг JDK 17, Maven-ийн локал cache ашиглан дараах командаар ажиллуулсан:

```bash
mvn -B -o -Dmaven.repo.local=/tmp/lab15-maven-repository \
  -f /tmp/lab15-validation/pom.xml clean verify
```

Эдгээр амжилттай гаралт нь Checkstyle болон GitHub Actions амжилттай болсон гэсэн нотолгоо биш.
GitHub-д push хийхэд DNS холболт амжилтгүй болсон; GitHub connector-оор файл үүсгэхэд
`403: Resource not accessible by integration` алдаа гарсан.
PR, main-ийн хамгаалалт, direct push-ийн татгалзал одоогоор баталгаажаагүй.
