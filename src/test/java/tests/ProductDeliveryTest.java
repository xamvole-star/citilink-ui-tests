package tests;

import helpers.Attach;
import org.junit.jupiter.api.*;
import pages.MainPage;
import pages.SearchPage;
import testbase.TestBase;

import static testdata.NavigationTestData.*;


public class ProductDeliveryTest extends TestBase {
    private final MainPage mainPage = new MainPage();
    private final SearchPage searchPage = new SearchPage();

    @Test
    @DisplayName("Проверка оформления доставки товара")
    void productDeliveryTest() {

        mainPage.openPage() // Открытие главной страницы и выбор города
                .acceptCookies()
                .selectCity(CITY)
                .acceptCookies();

        Attach.attachAsText("Выбранный город",CITY);
        Attach.attachAsText("Поисковый запрос",ITEM);

        searchPage.searchItem(ITEM) // Поиск товара
                .checkSearchResult(ITEM)
                .checkSearchList(PRODUCT_ITEM_NUMBER);

        mainPage.pressButton("Корзина");
        searchPage.orderVerification(); // Проверка добавленного товара

    }
}


