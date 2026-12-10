<p align="center"><strong><img src="src/test/resources/images/icons/citilink.png" alt="" height="32"> UI-автотесты Ситилинка</strong></p>

Три сценария проверяют сайт [Ситилинка](https://www.citilink.ru/). Один проходит путь от поиска ноутбука до корзины и сверяет цену и название товара. Два других проверяют навигацию и сообщение, которое видит покупатель при пустой выдаче.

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

[Сценарии](#что-проверяют-тесты) · [Как запустить](#запуск) · [Пример отчёта Allure](#что-видно-в-allure) · [Запуск в Jenkins](#запуск-в-jenkins) · [Уведомления в Telegram](#уведомления-в-telegram)

<a name="что-проверяют-тесты"></a>

**Что проверяют тесты**

| Сценарий | Ожидаемый результат |
| --- | --- |
| Навигация во Владивостоке | В шапке видны ожидаемые пункты меню и кнопки. Ссылки в подвале находятся в своих разделах, в разделе «Контакты» указан Владивосток. |
| Поиск ноутбука во Владивостоке и добавление в корзину | Название и цена товара из выдачи по запросу «Ноутбук apple» совпадают в карточке и корзине. Цена считывается с сайта во время теста. |
| Поиск «абракадабра» во Владивостоке | В заголовке появляется сообщение «По Вашему запросу «абракадабра» ничего не найдено.» |

Сценарии описаны в [NavigationContentTest](src/test/java/tests/NavigationContentTest.java) и [AddToCartTest](src/test/java/tests/AddToCartTest.java). Действия с элементами вынесены в [Page Object](src/test/java/pages), значение `CITY = "Владивосток"` и поисковые запросы - в [тестовые данные](src/test/java/testdata/NavigationTestData.java).

<a name="запуск"></a>

**Запуск**

Понадобятся JDK 17 или выше и доступ к сайту Ситилинка. Режим запуска задаёт флаг `USE_SELENOID` в [TestBase.java](src/test/java/testbase/TestBase.java).

| Режим | Подготовка                                                                                                                                                                                                                                       |
| --- |--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Локальный Chrome | Установите Chrome и задайте `USE_SELENOID = false`.                                                                                                                                                                                              |
| Chrome в Selenoid (по умолчанию) | При `USE_SELENOID = true` требуется запущенный Selenoid с Chrome 158.0. Адрес по умолчанию - `http://127.0.0.1:4444/wd/hub`. Другой адрес можно передать через переменную окружения `SELENOID_URL`. Для записи MP4 нужен видеорекордер Selenoid. |

Из корня проекта в Windows PowerShell:

```powershell
.\gradlew.bat clean test
.\gradlew.bat allureServe
```

В IntelliJ IDEA те же задачи можно выполнить в окне Gradle в порядке `clean` → `test` → `allureServe`. По окончании просмотра нажмите Stop, чтобы остановить сервер отчёта.

<a name="что-видно-в-allure"></a>

**Что видно в Allure**

В **Overview** показан прогон от 10 декабря 2026 года. Все три теста прошли за 48 секунд. Два сценария относятся к классу `AddToCartTest`, один - к `NavigationContentTest`.

![Обзор Allure за 10 декабря 2026 года - три теста прошли](src/test/resources/images/allure-overview.jpg)

В **Suites** открыт тест навигации. В его шагах видны выбор Владивостока, проверка кнопок в шапке и ссылок в подвале. В разделе **Tear down** доступны четыре вложения: скриншот страницы, её HTML, логи консоли браузера и «Видео теста» (706,1 Kb).

![Шаги теста навигации во Владивостоке и четыре вложения](src/test/resources/images/allure-test-details.jpg)

**Как найти видео нужного запуска**

Когда Chrome работает в Selenoid (`USE_SELENOID = true`), Selenoid записывает видео даже при запуске теста из IntelliJ IDEA на своём компьютере. После закрытия браузерной сессии тест скачивает MP4 и прикладывает его к отчёту. При запуске установленного на компьютере Chrome (`USE_SELENOID = false`) тест сохраняет скриншот, HTML страницы и логи консоли.

Имя MP4 содержит дату и время начала теста с точностью до миллисекунд и имя Java-метода. Например, `2026-12-09_22-08-30-521_navigationContentTest.mp4` - запись метода `navigationContentTest` за 9 декабря в 22:08:30.521. По имени метода удобно найти его записи в Selenoid, а по времени - выбрать нужный прогон.


<a name="запуск-в-jenkins"></a>

**Запуск в Jenkins**

Jenkins получает код из ветки `main` репозитория GitHub и запускает все тесты через Gradle Wrapper. Браузер открывается в Selenoid, а его адрес передаётся через переменную окружения `SELENOID_URL`.

В Jenkins, запущенном в Docker на Windows, шаг сборки выглядит так:

```bash
export SELENOID_URL=http://host.docker.internal:4444/wd/hub
chmod +x gradlew
./gradlew clean test
```

После выполнения тестов Jenkins формирует отчёт Allure из папки `build/allure-results`. Отчёт доступен на странице сборки по ссылке **Allure Report**, а его архив `allure-report.zip` можно скачать из артефактов сборки.

На скриншоте показана первая успешная сборка от 10 декабря 2026 года. Сборка вместе с публикацией отчёта заняла 55 секунд.

![Успешная сборка Jenkins и архив отчёта Allure](src/test/resources/images/jenkins-build.jpg)

В отчёте Allure, открытом из Jenkins, видны номер сборки, длительность прогона и результаты всех трёх сценариев. Все тесты прошли, время прогона - около 43 секунд.

![Результаты первого запуска в Jenkins - три успешных теста](src/test/resources/images/jenkins-allure-overview.jpg)

В отчёте негативного сценария поиска видны шаги теста, переданные параметры и четыре вложения. Видео в формате MP4 можно воспроизвести прямо в отчёте Jenkins или скачать вместе с остальными материалами теста.

![Шаги негативного сценария поиска и вложения Allure в Jenkins](src/test/resources/images/jenkins-allure-test-details.jpg)

<a name="уведомления-в-telegram"></a>

**Уведомления в Telegram**

После формирования отчёта Allure Jenkins запускает библиотеку [Allure Notifications](https://github.com/qa-guru/allure-notifications) версии 5.1.2. Отправка настроена в послесборочной операции **Post build task**. Токен бота и идентификатор чата хранятся в Jenkins Credentials и передаются через переменные окружения `BOT_TOKEN` и `CHAT_ID`, а не записываются в репозиторий.

В Telegram приходит сообщение с круговой диаграммой успешности, длительностью прогона, количеством тестов и результатами каждого тестового набора. В уведомлении также указана ссылка на отчёт Allure. Для открытия отчёта с другого устройства Jenkins должен быть доступен по сетевому адресу вместо `localhost`.

На примере уведомления все три сценария прошли успешно: два теста из `AddToCartTest` и один из `NavigationContentTest`.

<p align="center"><img src="src/test/resources/images/telegram.jpg" alt="Уведомление Telegram о результатах тестирования Ситилинка" width="437"></p>
