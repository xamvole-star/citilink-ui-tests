package tests;

import org.junit.jupiter.api.*;
import pages.MainPage;
import pages.SearchPage;
import testbase.TestBase;

import static testdata.NavigationTestData.CITY;

public class ProductDeliveryTest extends TestBase {
    private final MainPage mainPage = new MainPage();
    private final SearchPage searchPage = new SearchPage();

    @Test
    @DisplayName("Поиск товара: {value}")
    void productDeliveryTest() {

        mainPage.openPage() // Открытие главной страницы и выбор города
                .acceptCookies()
                .selectCity(CITY)
                .acceptCookies();

        searchPage.searchItem("Ноутбук apple"); // Поиск товара

    }
}


