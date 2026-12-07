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

//                // Проверка подвала сайта(Footer)
//                .checkFooter("Покупателям")
//                .checkFooterLink(FOOTERTITLESFORCUSTOMERS)
//                .checkFooter("Информация")
//                .checkFooterLink(FOOTERTITLESINFORMATION)
//                .checkFooter("Компания")
//                .checkFooterLink(FOOTERTITLECOMPANY)
//                .checkFooter("Контакты")


                //Проверка соответсвия ссылок заголовку подвала(Footer)
                .checkFooterSection("Покупателям", FOOTERTITLESFORCUSTOMERS)
                .checkFooterSection("Информация", FOOTERTITLESINFORMATION)
                .checkFooterSection("Компания", FOOTERTITLECOMPANY)
                .checkFooterContacts("Контакты", FOOTERCONTACTSLINK);

    }

}
