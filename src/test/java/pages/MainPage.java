package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.open;

public class MainPage {

    private final SelenideElement
            loginButton = $("[data-meta-name='UserButtonContainer']"),
            headerString = $("[data-meta-name='HeaderTopLinks']");


    @Step("Открытие главной страницы")
    public MainPage openPage() {
        open("/");
        return this;
    }

    @Step("Проверка кнопки входа")
    public MainPage chechLoginButton() {
        loginButton.shouldBe(visible).shouldHave(text("Войти"));
        return this;

    }

    @Step("Нажатие кнопки логин")
    public MainPage loginButton() {
        loginButton.click();
        return this;
    }

    @Step("Проверка загрузки страницы, появления верхней надписи")
    public MainPage headerString(String value) {
        headerString.shouldBe(visible).shouldHave(text(value));
        return this;
    }


}
