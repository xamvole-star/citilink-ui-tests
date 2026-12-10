<h1 align="center"><img src="src/test/resources/images/icons/citilink.png" alt="" height="32"> UI-автотесты Ситилинка</h1>

Три сценария проверяют сайт Ситилинка в Chrome для Владивостока. Один проходит путь от поиска ноутбука до корзины и сверяет цену и название товара. Два других проверяют навигацию и сообщение, которое видит покупатель при пустой выдаче.

<p align="center">
  <a href="https://www.jetbrains.com/idea/"><img src="src/test/resources/images/icons/idea.svg" height="44" width="44" alt="IntelliJ IDEA" title="IntelliJ IDEA"></a>
  <a href="https://dev.java/"><img src="src/test/resources/images/icons/java.svg" height="44" width="44" alt="Java" title="Java"></a>
  <a href="https://gradle.org/"><img src="src/test/resources/images/icons/gradle.svg" height="44" width="44" alt="Gradle" title="Gradle"></a>
  <a href="https://selenide.org/"><img src="src/test/resources/images/icons/selenide.svg" height="44" width="44" alt="Selenide" title="Selenide"></a>
  <a href="https://aerokube.com/selenoid/"><img src="src/test/resources/images/icons/selenoid.svg" height="44" width="44" alt="Selenoid" title="Selenoid"></a>
  <a href="https://allurereport.org/"><img src="src/test/resources/images/icons/allure.svg" height="44" width="44" alt="Allure Report" title="Allure Report"></a>
</p>

<p align="center">Java · JUnit Jupiter 6 · Selenide · Gradle · Selenoid · Allure Report</p>

[Сценарии](#что-проверяют-тесты) · [Как запустить](#запуск) · [Пример отчёта Allure](#что-видно-в-allure)

## Что проверяют тесты

| Сценарий | Ожидаемый результат |
| --- | --- |
| Навигация во Владивостоке | В шапке видны ожидаемые пункты меню и кнопки. Ссылки в подвале находятся в своих разделах, в разделе «Контакты» указан Владивосток. |
| Поиск ноутбука во Владивостоке и добавление в корзину | Название и цена товара из выдачи по запросу «Ноутбук apple» совпадают в карточке и корзине. Цена считывается с сайта во время теста. |
| Поиск «абракадабра» во Владивостоке | В заголовке появляется сообщение «По Вашему запросу «абракадабра» ничего не найдено.» |

Сценарии описаны в [NavigationContentTest](src/test/java/tests/NavigationContentTest.java) и [AddToCartTest](src/test/java/tests/AddToCartTest.java). Действия с элементами вынесены в [Page Object](src/test/java/pages), значение `CITY = "Владивосток"` и поисковые запросы — в [тестовые данные](src/test/java/testdata/NavigationTestData.java).

## Запуск

Понадобятся JDK 17 или выше и доступ к сайту Ситилинка. Режим запуска задаёт флаг `USE_SELENOID` в [TestBase.java](src/test/java/testbase/TestBase.java).

| Режим | Подготовка |
| --- | --- |
| Локальный Chrome | Установите Chrome и задайте `USE_SELENOID = false`. |
| Chrome в Selenoid (по умолчанию) | При `USE_SELENOID = true` требуется запущенный Selenoid с Chrome 158.0. Адрес по умолчанию — `http://127.0.0.1:4444/wd/hub`. Другой адрес можно передать через переменную окружения `SELENOID_URL`. Для записи MP4 нужен видеорекордер Selenoid. |

Из корня проекта в Windows PowerShell:

```powershell
.\gradlew.bat clean test
.\gradlew.bat allureServe
```

В IntelliJ IDEA те же задачи можно выполнить в окне Gradle в порядке `clean` → `test` → `allureServe`. По окончании просмотра нажмите Stop, чтобы остановить сервер отчёта.

## Что видно в Allure

Откройте **Suites**, выберите тест и раскройте шаги. В **Tear down** доступны скриншот страницы, её исходный код и логи консоли браузера. При запуске через Selenoid тест также прикладывает MP4 с записью сессии.

В сценарии с корзиной раскройте текстовое вложение **«Выбранный город»**. При запуске с текущими тестовыми данными ожидаемое значение — **Владивосток**.

На скриншоте ниже показан обзор Allure из предыдущего локального прогона, до перехода на Владивосток.

![Allure: три успешных теста, два в AddToCartTest и один в NavigationContentTest](src/test/resources/images/allure-overview.webp)
