package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.MainPage;
import testbase.TestBase;

import static testdata.NavigationTestData.*;

public class NavigationContentTest extends TestBase {
    MainPage mainPage = new MainPage();

    @Test
    @DisplayName("Проверка элементов навигации Ситилинк")
    void navigationContentTest() {
        mainPage.openPage()
                .acceptCookies()
                .selectCity(CITY)
                .acceptCookies()

                // Проверка верхней навигации
                .checkHeaderText(HEADERMENU)

                // Проверка шапки сайта(Header)
                .checkCatalog("Каталог товаров")
                .checkButtonAvailable(HEADER_BUTTONS)

                //Проверка соответсвия ссылок заголовку подвала(Footer)
                .checkFooterSection("Покупателям", FOOTERTITLESFORCUSTOMERS)
                .checkFooterSection("Информация", FOOTERTITLESINFORMATION)
                .checkFooterSection("Компания", FOOTERTITLECOMPANY)
                .checkFooterContacts("Контакты", FOOTERCONTACTSLINK);

    }

}
