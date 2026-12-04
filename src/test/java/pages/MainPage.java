package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.open;

public class MainPage {

    private final SelenideElement acceptCookiesButton = $("[data-meta-name='UserButtonContainer']"),
            headerTopLinks = $("[data-meta-name='HeaderTopLinks']"),
            checkLoginButton = $(byText("Я согласен")), //Кнопка согласия принития cookies
            citySelectionButton = $("[data-meta-name='CityChangeButton']"), //Кнопка выбора горда
            citySearchInput = $("[name='search-city']"), //Поле ввода поиска города
            citySelectionPopup = $("[data-meta-name='CityChangePopup']"),//Всплывающее окно выбора города
            catalogButton = $("[data-meta-name='DesktopHeaderFixed__catalog-menu']"), //Каталог товаров
            wishListButton = $("[data-meta-name='WishlistButton']"); //Кнопка Избранное


    @Step("Открытие главной страницы")
    public MainPage openPage() {
        open("/");
        return this;
    }

    @Step("Проверка кнопки входа")
    public MainPage checkLoginButton() {
        acceptCookiesButton.shouldBe(visible).shouldHave(text("Войти"));
        return this;

    }

    @Step("Нажатие кнопки логин")
    public MainPage loginButton() {
        acceptCookiesButton.click();
        return this;
    }

    @Step("Проверка загрузки страницы, загрузка хедеров")
    public MainPage checkHeaderText(String value) {
        headerTopLinks.shouldBe(visible).shouldHave(text(value));
        return this;
    }

    @Step("Принятие cookie-баннера")
    public MainPage acceptCookies() {
        if (checkLoginButton.isDisplayed()) {
            checkLoginButton.click();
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

    @Step("Проверка наличия кнопки {value}")
    public MainPage checkButtonAviable(String value) {
        wishListButton.shouldBe(visible);
        return this;
    }
}


