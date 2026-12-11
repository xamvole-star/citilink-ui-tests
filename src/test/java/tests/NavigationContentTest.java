package tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.MainPage;
import testbase.TestBase;

import static testdata.NavigationTestData.*;

@Epic("Интернет магазин citilink")
public class NavigationContentTest extends TestBase {
    MainPage mainPage = new MainPage();

    @Test
    @Feature("Навигация")
    @DisplayName("Проверка элементов навигации Ситилинк")
    @Tag("smoke")
    @Tag("regression")
    @Tag("navigation")
    void navigationContentTest() {
        mainPage.openPage()
                .acceptCookies()
                .selectCity(CITY)
                .acceptCookies()

                // Проверка верхней навигации
                .checkHeaderText(HEADER_MENU)

                // Проверка шапки сайта(Header)
                .checkCatalog("Каталог товаров")
                .checkButtonAvailable(HEADER_BUTTONS)

                //Проверка соответсвия ссылок заголовку подвала(Footer)
                .checkFooterSection("Покупателям", FOOTER_TITLES_FOR_CUSTOMERS)
                .checkFooterSection("Информация", FOOTER_TITLES_INFORMATION)
                .checkFooterSection("Компания", FOOTER_TITLE_COMPANY)
                .checkFooterContacts("Контакты", FOOTER_CONTACTS_LINKS);

    }

}
