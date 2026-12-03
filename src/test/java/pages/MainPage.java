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
            checkLoginButton = $(byText("Я согласен")),
            citySelectionButton = $("[data-meta-name='CityChangeButton']"),
            citySearchInput = $("[name='search-city']"),
            citySelectionPopup = $("[data-meta-name='CityChangePopup']"),
            catalogButton = $("[data-meta-name='DesktopHeaderFixed__catalog-menu']");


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

    @Step("Принятие cookie-баннера при его наличии")
    public MainPage acceptCookies() {
        if (checkLoginButton.isDisplayed()) {
            checkLoginButton.click();
        }
        return this;
    }

    @Step("Проверка выбора города Владивосток")
    public MainPage selectCity(String city) {

        if (!citySelectionButton.has(exactText(city))) {
            citySelectionButton.click();
            citySelectionPopup.shouldBe(visible);
            citySearchInput.setValue(city);
            citySelectionPopup.$(byText(city)).click();
//           $("[rel='nofollow']").shouldBe(text(city)).click(); странный локатор вышел
        }
        citySelectionButton.shouldHave(exactText(city));
        return this;
    }

    @Step("Проверки верхних кнопок меню")
    public MainPage checkCatalog(String catalogName) {
        catalogButton.shouldBe(visible).shouldHave(text(catalogName));
        return this;
    }
}


