package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.MainPage;
import testbase.TestBase;

public class NavigationContentTest extends TestBase {
    MainPage mainPage = new MainPage();

    @Test
    @DisplayName("Проверка открытия главной страницы ситилик")
    void navigationContentTest() {
        mainPage.openPage()
                .checkHeaderText("Журнал")
                .checkHeaderText("Акции")
                .checkHeaderText("Доставка")
                .checkHeaderText("Магазины")
                .checkHeaderText("Конфигуратор ПК")
                .checkHeaderText("Магазины")
                .checkHeaderText("Обратная связь")
                .checkLoginButton()
                .acceptCookies()
                .selectCity("Москва");


    }

}
