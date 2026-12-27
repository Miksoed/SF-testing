# Автотесты: python.org и Android-приложение Wikipedia

Java 11+, Maven, TestNG, Selenium 4.44, Appium Java Client 10.1.1, WebDriverManager.

## Что проверяется

**Сайт https://www.python.org** (4 сценария, 7 запусков с DataProvider):
1. Отображаются логотип, меню и форма поиска.
2. Пункты меню About, Downloads, Documentation открывают свои разделы.
3. Поиск возвращает результаты по запросу.
4. Поиск без совпадений показывает «No results found.».

**Wikipedia для Android** (4 сценария):
1. Отображается строка поиска.
2. Поиск находит статью «Selenium (software)».
3. Заголовок открытой статьи корректен.
4. Статья прокручивается до раздела References.

## Структура

    src/test/java/pages/       BasePage, web/ и mobile/ (Page Object)
    src/test/java/tests/       web/ и mobile/
    src/test/java/utils/       Config, DriverFactory
    src/test/resources/        config.properties
    testng-web.xml, testng-mobile.xml

## Веб-тесты

Нужны JDK 11+, Maven 3.8+, Edge (по умолчанию), Chrome или Firefox и интернет.

    mvn clean test
    mvn clean test -Dweb.headless=true
    mvn clean test -Dweb.browser=chrome
    mvn clean test -Dweb.browser=firefox

## Мобильные тесты

### 1. Окружение
1. Установите Android Studio, в Device Manager создайте эмулятор (рекомендуется Pixel, API 34, образ с Google APIs).
2. Задайте переменную `ANDROID_HOME` (путь к SDK) и `JAVA_HOME`; добавьте `platform-tools` в `PATH`.
3. Установите Node.js LTS, затем Appium и драйвер:

        npm install -g appium
        appium driver install uiautomator2

### 2. Приложение
Скачайте APK Wikipedia с официального сайта Wikimedia:
https://releases.wikimedia.org/mobile/android/wikipedia/stable/

Локаторы сверены с исходным кодом версии `r/50625-r-2026-12-14`.

    adb install -r путь/к/wikipedia.apk

### 3. Запуск
1. Запустите эмулятор и проверьте `adb devices`.
2. В отдельном терминале выполните `appium`.
3. Выполните:

        mvn clean test -Dsuite=testng-mobile.xml

Другое устройство: `-Dandroid.device=<id из adb devices>`.
Вместо установки вручную можно передать `-Dapk.path=/полный/путь/wikipedia.apk`.

Перед каждым тестом данные приложения очищаются, поэтому на личном телефоне запускать не стоит.

## Настройки
Значения по умолчанию лежат в `src/test/resources/config.properties`; любое переопределяется через `-Dключ=значение`.

## Отчёты
После запуска: `target/surefire-reports/index.html` и `emailable-report.html`.

## CI
`.github/workflows/web-tests.yml` запускает веб-тесты в Chrome в headless-режиме.

## Проверенное окружение
Заполнить после прогона: ОС, версия браузера, устройство и версия Android, версия Wikipedia.
