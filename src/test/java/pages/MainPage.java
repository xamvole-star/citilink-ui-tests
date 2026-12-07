package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    private final SelenideElement
            loginButton = $("[data-meta-name='UserButtonContainer']"),// Хеадер страницы Журнал, Акции, Конфигуратор, ПК, Доставка, Магазины, Обратная связь
            headerTopLinks = $("[data-meta-name='HeaderTopLinks']"),
            acceptCookiesButton = $(byText("Я согласен")), //Кнопка согласия принития cookies
            citySelectionButton = $("[data-meta-name='CityChangeButton']"), //Кнопка выбора горда
            citySearchInput = $("[name='search-city']"), //Поле ввода поиска города
            citySelectionPopup = $("[data-meta-name='CityChangePopup']"), //Всплывающее окно выбора города
            catalogButton = $("[data-meta-name='DesktopHeaderFixed__catalog-menu']"), //Каталог товаров
            headerButtons = $("[data-meta-name='UserButtonContainer']").parent(); //Кнопки Войти, Избранное,Сравнение, Корзина

    private final ElementsCollection
            footerTitles = $$("footer h5"); //Коллекция заголовков подвала

    @Step("Открытие главной страницы")
    public MainPage openPage() {
        open("/");
        return this;
    }

    @Step("Проверка кнопок шапки сайта")
    public MainPage checkButtonAvailable(String[] buttons) {
        for (String value : buttons) {
            headerButtons.$(byText(value)).shouldBe(visible);
        }
        return this;
    }

    @Step("Нажатие кнопки {value}")
    public MainPage pressButton(String value) {
        headerButtons.shouldBe(visible).
                $(byText(value))
                .shouldBe(enabled)
                .scrollIntoCenter()
                .hover()
                .click();
        return this;
    }

    @Step("Проверка элементов верхней навигации")
    public MainPage checkHeaderText(String[] headerLink) {
        for (String value : headerLink) {
            headerTopLinks.$(byText(value)).shouldBe(visible);
        }
        return this;
    }

    @Step("Принятие cookie-баннера")
    public MainPage acceptCookies() {
        if (acceptCookiesButton.isDisplayed()) {
            acceptCookiesButton.click();
        }
        return this;
    }

    @Step("Проверка выбора города {city}")
    public MainPage selectCity(String city) {
        if (!citySelectionButton.has(exactText(city))) {
            citySelectionButton.click();
            citySelectionPopup.shouldBe(visible);
            citySearchInput.setValue(city);
            citySelectionPopup.$(byText(city)).click();
        }
        citySelectionButton.shouldHave(exactText(city));
        return this;
    }

    @Step("Проверки верхних кнопок меню {catalogName}")
    public MainPage checkCatalog(String catalogName) {
        catalogButton.shouldBe(visible).shouldHave(text(catalogName));
        return this;
    }

    @Step("Проверка ссылок раздела подвала: {section}")
    public MainPage checkFooterSection(String section, String[] links) {
        for (String value : links) {
            footerTitles
                    .findBy(exactText(section))
                    .parent()
                    .$$("a")
                    .findBy(exactText(value))
                    .shouldBe(visible);
        }
        return this;
    }

    @Step("Проверка контактов футера сайта")
    public MainPage checkFooterContacts(String section, String[] contactsLink) {
        SelenideElement contacts = footerTitles.findBy(exactText(section))
                .parent()
                .parent();
        for (String value : contactsLink) {
            contacts.$(byText(value))
                    .scrollTo()
                    .shouldBe(visible);
        }
        return this;
    }
}


