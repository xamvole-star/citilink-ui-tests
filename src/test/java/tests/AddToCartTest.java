package tests;

import helpers.Attach;
import org.junit.jupiter.api.*;
import pages.MainPage;
import pages.SearchPage;
import testbase.TestBase;

import static testdata.NavigationTestData.*;


public class AddToCartTest extends TestBase {
    private final MainPage mainPage = new MainPage();
    private final SearchPage searchPage = new SearchPage();

    @Test
    @DisplayName("Выбор города, поиск товара, добавление в корзину, проверка добавленного товара")
    void productDeliveryTest() {

        mainPage.openPage() // Открытие главной страницы и выбор города
                .acceptCookies()
                .selectCity(CITY)
                .acceptCookies();

        Attach.attachAsText("Выбранный город", CITY);
        Attach.attachAsText("Поисковый запрос", ITEM);

        searchPage.searchItem(ITEM) // Поиск товара
                .checkSearchResult(ITEM)
                .addProductToCart(PRODUCT_ITEM_NUMBER);

        mainPage.pressButton("Корзина");
        searchPage.orderVerification(); // Проверка добавленного товара

    }

    @Test
    @DisplayName("При поиске несуществующего товара отображается сообщение об отсутствии результатов")
    void negativeTest() {
        mainPage.openPage()
                .acceptCookies()
                .selectCity(CITY)
                .acceptCookies();

        searchPage.searchItem(MISSING_ITEM) // Поиск товара
                .checkNoSearchResults(MISSING_ITEM);
    }

    @Test
    @DisplayName("Удаление товара из корзины")
    void removeProductFromCartTest() {

        mainPage.openPage()
                .acceptCookies()
                .selectCity(CITY)
                .acceptCookies();

        searchPage.searchItem(ITEM)
                .checkSearchResult(ITEM)
                .addProductToCart(PRODUCT_ITEM_NUMBER);

        mainPage.pressButton("Корзина");

        searchPage.orderVerification()
                .deleteItem()
                .checkEmptyCart();

    }

}


