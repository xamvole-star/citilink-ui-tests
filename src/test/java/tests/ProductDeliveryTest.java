package tests;

import org.junit.jupiter.api.*;
import pages.MainPage;
import testbase.TestBase;

import static testdata.NavigationTestData.CITY;

public class ProductDeliveryTest extends TestBase {
    private final MainPage mainPage = new MainPage();

    @Test
    @DisplayName("Проверка оформления доставки товара")
    void productDeliveryTest() {

        mainPage.openPage()
                .acceptCookies()
                .selectCity(CITY)
                .acceptCookies();
    }
}


