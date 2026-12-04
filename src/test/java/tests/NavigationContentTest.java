package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.MainPage;
import testbase.TestBase;

public class NavigationContentTest extends TestBase {
    MainPage mainPage = new MainPage();

    private final String[] expectedFooterTitles = {
            "Покупателям",
            "Информация",
            "Компания",
            "Контакты"
    };


    @Test
    @DisplayName("Проверка элементов навигации Ситилинк: {value}")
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

                // Проверка шапки сайта(Header)
                .checkLoginButton()
                .checkCatalog("Каталог товаров")
                .checkButtonAviable("Избранное")
                .checkButtonAviable("Сравнение")
                .checkButtonAviable("Корзина")

                // Проверка подвала сайта(Footer)
                .checkFooter("Покупателям")
                .checkFooter(expectedFooterTitles);

    }

}
