<p align="center"><strong><img src="src/test/resources/images/icons/citilink.png" alt="" height="32"> UI-автотесты Ситилинка</strong></p>

Проект автоматизации UI-тестирования интернет-магазина [Ситилинк](https://www.citilink.ru/). Проверяются навигация, поиск товаров и работа с корзиной.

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
<p align="center">Java · JUnit  · Selenide · Gradle · Selenoid · Jenkins · Allure Report · Telegram</p>

[Сценарии](#сценарии) · [Запуск](#запуск) · [Jenkins](#jenkins) · [Allure](#allure) · [Telegram](#telegram)

<a name="сценарии"></a>

**Что проверяют тесты**

| Сценарий | Ожидаемый результат |
| --- | --- |
| Проверка навигации | Корректно отображаются пункты меню, кнопки и ссылки в подвале. |
| Поиск и добавление товара в корзину | Название и цена товара совпадают в поисковой выдаче и корзине. |
| Негативный поиск | Отображается сообщение об отсутствии результатов. |
| Удаление товара из корзины | После удаления отображается сообщение о пустой корзине. |

Используется [Page Object](src/test/java/pages), [тестовые данные](src/test/java/testdata) вынесены отдельно. Тесты сгруппированы по функциональности и критичности с помощью аннотаций Allure и тегов JUnit: `smoke`, `regression`, `cart`, `search`, `navigation`.

<a name="запуск"></a>

**Запуск тестов**

Требуется JDK 17 или выше. По умолчанию тесты запускаются локально в Chrome. Для удалённого запуска используется параметр `remote` или переменная окружения `SELENOID_URL`.

```powershell
.\gradlew.bat clean test
.\gradlew.bat allureServe
```

Запуск отдельной группы:

```powershell
.\gradlew.bat clean test -Ptag=smoke
```

В IntelliJ IDEA доступны отдельные задачи Gradle: `smokeTest`, `regressionTest`, `cartTest`, `searchTest`, `navigationTest`. Параметры `browser`, `browserVersion` и `browserSize` позволяют задавать настройки браузера без изменения кода.

<a name="jenkins"></a>

**Запуск в Jenkins**

Jenkins получает код из GitHub, запускает тесты через Gradle в Selenoid и публикует отчёт Allure.

```bash
export SELENOID_URL=http://host.docker.internal:4444/wd/hub
chmod +x gradlew
./gradlew clean test
```

<a name="allure"></a>

**Отчёт Allure**

В отчёте отображаются результаты, шаги, теги, критичность и владелец тестов.

![Обзор отчёта Allure в Jenkins](src/test/resources/images/jenkins-allure-overview.jpg)

К тестам прикрепляются скриншоты, HTML страницы, логи Chrome, а при запуске в Selenoid — видео MP4. Название видео содержит дату, время и имя тестового метода.

![Шаги теста и вложения Allure](src/test/resources/images/jenkins-allure-test-details.jpg)

<a name="telegram"></a>

**Уведомления в Telegram**

После публикации отчёта Jenkins отправляет результаты тестов, диаграмму и ссылку на Allure с помощью [Allure Notifications](https://github.com/qa-guru/allure-notifications). Токен бота и ID чата хранятся в Jenkins Credentials.

<p align="center"><img src="src/test/resources/images/telegram.jpg" alt="Уведомление Telegram о результатах тестирования" width="437"></p>
