# Лаб 15: Git workflow, PR review, CI

**Овог нэр:** А.Адъяахүү
**Оюутны код:** B232270125
**GitHub:** B232270125
**Хамтрагч:** байхгүй, ганцаарчилсан хувилбараар хийсэн.

## Орчин (results/versions.txt)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2-1-26.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2-1-26.04.1-Ubuntu, mixed mode, sharing)
Apache Maven 3.9.12
Maven home: /usr/share/maven
Java version: 17.0.21.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.58.1-microsoft-standard-wsl2", arch: "amd64", family: "unix"
```

## Хэсэг 1: Хамгаалагдсан main

Ruleset `protect-main` (Enforcement: Active, Target: main):

- Require a pull request before merging (Required approvals: 0, ганцаарчилсан хувилбар)
- Require status checks to pass: `build`
- Require branches to be up to date before merging
- Block force pushes
- Bypass list: хоосон

`results/direct-push-rejected.txt`-ийн татгалзсан мөрүүд:

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

## Хэсэг 2-3: PR #1 (multiply, divide)

PR #1: https://github.com/B232270125/lab15-sqat/pull/1

Ганцаараа хийсэн тул нэг цаг завсарласны дараа өөрийн PR-ыг checklist-ээр шалгаж 2 inline сэтгэгдэл бичсэн. Мөн AI-аар diff-ээ review хийлгэж, олдвор бүрийн шийдвэрийг `review-ai.md`-д баримтжуулсан.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| `divide(Integer.MIN_VALUE, -1)` overflow болдог, тест байхгүй | 1. Зөв байдал | Зассан: `divideMinValueByMinusOne` тест нэмсэн (d3a123c) |
| `assertThrows` нь exception-ий message-ийг шалгахгүй | 2. Тестүүд | Няцаасан: шаардлага нь зөвхөн exception-ий төрлийг заасан, message шалгавал текстэд хэт уяарна |

## Хэсэг 4: PR #2 (улаан CI-ийг зориуд үзэх)

PR #2: https://github.com/B232270125/lab15-sqat/pull/2

1-р commit (Checkstyle улаан), `results/pr2-1-checkstyle.txt`:

```text
[ERROR] Calculator.java:[38,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] Calculator.java:[39,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] You have 6 Checkstyle violations.
```

6 зөрчил: нэршил 1, NeedBraces 1, WhitespaceAround 4.

2-р commit (JaCoCo улаан), `results/pr2-2-coverage.txt`:

```text
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

3-р commit (ногоон), `results/pr2-3-green.txt`: 0 Checkstyle violations, Tests run: 17, All coverage checks have been met, BUILD SUCCESS.

**Яагаад эхний логт JaCoCo гараагүй вэ?** Maven-ий lifecycle фазуудыг дарааллаар ажиллуулдаг. Checkstyle нь `validate` фазад ажилладаг тул хамгийн эхэнд унадаг. Build тэнд зогсдог учраас `test`, `verify` фазад ажиллах Surefire, JaCoCo хэзээ ч ажиллахгүй. Тиймээс хаалгуудыг нэг нэгээр нь харахын тулд эхлээд хэв маягийг зассан.

## Дүгнэлт

Review нь CI-ийн барьж чадахгүй зүйлийг олсон: `divide(Integer.MIN_VALUE, -1)` гэсэн хязгаарын тохиолдол, тестийн дутагдал зэргийг зөвхөн хүн (эсвэл AI) бодож олсон. Checkstyle нь `Percent_Of` нэр, хаалтгүй `if`, зайгүй оператор зэргийг хүнээс илүү найдвартай, үргэлж ижилхэн барьсан. JaCoCo нь тестгүй код орохыг автоматаар зогсоосон. Review нь утгыг, CI нь дүрмийг шалгадаг тул хоёр нь бие биенийг орлохгүй. Ruleset нь main руу шууд push хийхийг үнэхээр хаасан нь туршилтаар батлагдсан. Лекц 15-ын "жижиг PR, түргэн эргэлт" зарчим батлагдсан: PR бүр жижиг байсан учраас улаан CI-ийн шалтгааныг тэр дор нь олж зассан. Ганцаараа ажиллахад өөрийнхөө кодыг өөрөө шалгахад хэцүү, нэг цаг завсарласан ч гэсэн өөрийн алдааг харах бэрх байсан. Энэ процессыг курсын төслүүддээ хэрэглэнэ, ялангуяа ruleset болон CI-ийн хаалгыг.
