# Гороскоп

GUI-приложение, которое тянет прогноз с сайта: автономно открывает headless-браузер (Playwright), забирает страницу, разбирает нужный блок через JSoup и показывает в окне. Без ручного копирования текста.

## Стек

- Java 21
- Swing (или JavaFX — что у вас)
- Playwright (headless Chromium, ожидание загрузки)
- JSoup (селекторы, извлечение данных)
- Сборка: Maven (package → jpackage)

## Запуск

1. `mvn package`
2. `java -jar target/ИМЯ-JAR.jar`

## Установщик для Windows

Собирается jpackage (JDK 21, `--type exe`):
`mvn org.panteleyev:jpackage-maven-plugin:1.6.0:jpackage`
На выходе `target/dist/ИМЯ-EXE.exe` — установщик с ярлыком, ставится в Program Files.
