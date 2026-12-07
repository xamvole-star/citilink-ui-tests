package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Disabled;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.open;

public class MainPage {

    private final SelenideElement
            loginButton = $("[data-meta-name='UserButtonContainer']"),
            headerTopLinks = $("[data-meta-name='HeaderTopLinks']"),
            acceptCookiesButton = $(byText("Я согласен")), //Кнопка согласия принития cookies
            citySelectionButton = $("[data-meta-name='CityChangeButton']"), //Кнопка выбора горда
            citySearchInput = $("[name='search-city']"), //Поле ввода поиска города
            citySelectionPopup = $("[data-meta-name='CityChangePopup']"), //Всплывающее окно выбора города
            catalogButton = $("[data-meta-name='DesktopHeaderFixed__catalog-menu']"), //Каталог товаров
            headerButtons = loginButton.parent(); //Кнопки Войти, Избранное,Сравнение, Корзина


    //footerAll = $("footer"); //Весь подвал сайта

    private final ElementsCollection
            footerTitles = $$("footer h5"); //Коллекция заголовков подвала
//            footerLinks = $$("footer a"); //Коллекция ссылок подвала


    @Step("Открытие главной страницы")
    public MainPage openPage() {
        open("/");
        return this;
    }

    @Step("Проверка кнопки входа")
    public MainPage checkLoginButton() {
        loginButton.shouldBe(visible).shouldHave(text("Войти"));
        return this;

    }

    @Step("Нажатие кнопки логин")
    public MainPage loginButton() {
        loginButton.click();
        return this;
    }

    @Step("Проверка загрузки страницы, загрузка хедеров")
    public MainPage checkHeaderText(String value) {
        headerTopLinks.shouldBe(visible).shouldHave(text(value));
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

    @Step("Проверки верхних кнопок меню")
    public MainPage checkCatalog(String catalogName) {
        catalogButton.shouldBe(visible).shouldHave(text(catalogName));
        return this;
    }

    @Step("Проверка наличия кнопки")
    public MainPage checkButtonAviable(String value) {
        headerButtons.$(byText(value)).shouldBe(visible);
        return this;
    }

    @Step("Проверка заголовка  подвала {value}")
    public MainPage checkFooter(String value) {
        footerTitles.findBy(text(value)).scrollTo().shouldBe(visible);
        return this;
    }

//    @Disabled
//    @Step("Проверка ссылки подвала")
//    public MainPage checkFooterLink(String[] expectedFooterTitles) {
//        for (String value : expectedFooterTitles) {
//            footerLinks.findBy(text(value)).scrollTo().shouldBe(visible);
//        }
//        return this;
//    }

    @Step("Провека футера, что все ссылки соответсвуют заголовку")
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
            contacts.$(byText(value)).scrollTo().shouldBe(visible);
        }
        return this;
    }
}


