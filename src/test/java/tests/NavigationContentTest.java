package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.MainPage;
import testbase.TestBase;

public class NavigationContentTest extends TestBase {
    MainPage mainPage = new MainPage();

    @Test
    @DisplayName("Проверка элементов навигации Ситилинк")
    void navigationContentTest() {
        mainPage.openPage()
                .acceptCookies()
                .selectCity("Арсеньев")
                .acceptCookies()

                // Проверка верхней навигации
                .checkHeaderText("Журнал")
                .checkHeaderText("Акции")
                .checkHeaderText("Доставка")
                .checkHeaderText("Магазины")
                .checkHeaderText("Конфигуратор ПК")
                .checkHeaderText("Обратная связь")

                // Проверка основных кнопок
                .checkLoginButton()
                .checkCatalog("Каталог товаров")
                .checkButtonAviable("Избранное")
                .checkButtonAviable("Сравнение")
                .checkButtonAviable("Корзина");

    }

}
