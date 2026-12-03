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
                .headerString("Журнал")
                .headerString("Акции")
                .headerString("Доставка")
                .headerString("Магазины")
                .headerString("Конфигуратор ПК")
                .headerString("Обратная связь")
                .chechLoginButton()
                .loginButton();


    }

}
