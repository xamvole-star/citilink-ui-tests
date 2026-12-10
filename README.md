<p align="center"><strong><img src="src/test/resources/images/icons/citilink.png" alt="" height="32"> UI-автотесты Ситилинка</strong></p>

Проект UI-автотестов интернет-магазина [Ситилинк](https://www.citilink.ru/): навигация, поиск товаров и работа с корзиной. Тестирование выполняется в Chrome для Владивостока.

<p align="center">
  <a href="https://www.jetbrains.com/idea/"><img src="src/test/resources/images/icons/idea.svg" height="44" width="44" alt="IntelliJ IDEA" title="IntelliJ IDEA"></a>
  <a href="https://dev.java/"><img src="src/test/resources/images/icons/java.svg" height="44" width="44" alt="Java" title="Java"></a>
  <a href="https://gradle.org/"><img src="src/test/resources/images/icons/gradle.svg" height="44" width="44" alt="Gradle" title="Gradle"></a>
  <a href="https://selenide.org/"><img src="src/test/resources/images/icons/selenide.svg" height="44" width="44" alt="Selenide" title="Selenide"></a>
  <a href="https://aerokube.com/selenoid/"><img src="src/test/resources/images/icons/selenoid.svg" height="44" width="44" alt="Selenoid" title="Selenoid"></a>
  <a href="https://www.jenkins.io/"><img src="src/test/resources/images/icons/jenkins.svg" height="44" width="44" alt="Jenkins" title="Jenkins"></a>
  <a href="https://allurereport.org/"><img src="src/test/resources/images/icons/allure.svg" height="44" width="44" alt="Allure Report" title="Allure Report"></a>
  <a href="https://telegram.org/"><img src="src/test/resources/images/icons/telegram.svg" height="44" width="44" alt="Telegram" title="Telegram"></a>
</p>

<p align="center">Java · JUnit Jupiter 6 · Selenide · Gradle · Selenoid · Jenkins · Allure Report · Telegram</p>

[Сценарии](#сценарии) · [Запуск](#запуск) · [Jenkins](#jenkins) · [Allure](#allure) · [Telegram](#telegram)

<a name="сценарии"></a>

**Что проверяют тесты**

| Сценарий | Ожидаемый результат |
| --- | --- |
| Проверка навигации | Пункты меню, кнопки, ссылки в подвале и город в контактах отображаются корректно. |
| Поиск и добавление товара в корзину | Название и цена ноутбука совпадают в выдаче, карточке товара и корзине. |
| Негативный поиск | При отсутствии товаров отображается сообщение о пустой выдаче. |

Тесты: [NavigationContentTest](src/test/java/tests/NavigationContentTest.java), [AddToCartTest](src/test/java/tests/AddToCartTest.java). Действия с элементами вынесены в [Page Object](src/test/java/pages), тестовые данные — в [NavigationTestData](src/test/java/testdata/NavigationTestData.java).

<a name="запуск"></a>

**Запуск тестов**

Требуется JDK 17 или выше. Режим запуска задаётся в [TestBase.java](src/test/java/testbase/TestBase.java):

| Режим | Настройка |
| --- | --- |
| Локальный Chrome | `USE_SELENOID = false` |
| Selenoid (по умолчанию) | `USE_SELENOID = true`, Chrome 158.0 |

Адрес Selenoid по умолчанию — `http://127.0.0.1:4444/wd/hub`. Его можно изменить через переменную окружения `SELENOID_URL`. Для записи видео требуется видеорекордер Selenoid.

Запуск из корня проекта в PowerShell:

```powershell
.\gradlew.bat clean test
.\gradlew.bat allureServe
```

<a name="jenkins"></a>

**Запуск в Jenkins**

Jenkins получает код из GitHub, запускает тесты в Selenoid и публикует отчёт Allure. Шаг сборки для Jenkins в Docker на Windows:

```bash
export SELENOID_URL=http://host.docker.internal:4444/wd/hub
chmod +x gradlew
./gradlew clean test
```

Результаты берутся из `build/allure-results`. Готовый отчёт доступен на странице сборки по ссылке **Allure Report** и сохраняется в артефактах.

<a name="allure"></a>

**Отчёт Allure**

Пример успешного запуска в Jenkins: три теста прошли, доступны результаты и подробные шаги каждого сценария.

![Обзор отчёта Allure в Jenkins](src/test/resources/images/jenkins-allure-overview.jpg)

К тестам прикрепляются скриншот, HTML страницы, логи браузера и при запуске в Selenoid — видео MP4. Имя видео содержит дату, время с точностью до миллисекунд и название Java-метода, что упрощает поиск записи нужного запуска.

![Шаги теста и вложения Allure](src/test/resources/images/jenkins-allure-test-details.jpg)

<a name="telegram"></a>

**Уведомления в Telegram**

После публикации Allure библиотека [Allure Notifications 5.1.2](https://github.com/qa-guru/allure-notifications) отправляет результаты тестов, диаграмму и ссылку на отчёт в Telegram. Отправка выполняется через Post build task, токен бота и ID чата хранятся в Jenkins Credentials. Для открытия отчёта с другого устройства требуется доступный сетевой адрес Jenkins.

<p align="center"><img src="src/test/resources/images/telegram.jpg" alt="Уведомление Telegram о результатах тестирования" width="437"></p>
