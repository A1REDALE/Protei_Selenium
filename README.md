# Protei_Selenium

Автотесты на Selenium + TestNG для тестирования веб-приложения qa-test
.

## Запуск

```bash
# Запуск сервера
./gradlew run

# Запуск тестов (в другом терминале)
./gradlew test

# Или одной командой
./gradlew runTest

# Headless режим (без открытия браузера)
./gradlew testHeadless

# Конкретный браузер
./gradlew testSingleBrowser -Pbrowser=CHROME
./gradlew testSingleBrowser -Pbrowser=FIREFOX
./gradlew testSingleBrowser -Pbrowser=EDGE

# Все браузеры
./gradlew testAllBrowsers