package tests;

import helpers.Attach;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.*;
import pages.MainPage;
import pages.SearchPage;
import testbase.TestBase;

import static testdata.NavigationTestData.*;


public class AddToCartTest extends TestBase {
    private final MainPage mainPage = new MainPage();
    private final SearchPage searchPage = new SearchPage();

    @Test
    @Feature("Корзина")
    @DisplayName("Выбор города, поиск товара, добавление в корзину, проверка добавленного товара")
    @Tag("smoke")
    @Tag("regression")
    @Tag("cart")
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
    @Feature("Поиск")
    @DisplayName("Негативный поиск")
    @Tag("regression")
    @Tag("search")
    void negativeTest() {
        mainPage.openPage()
                .acceptCookies()
                .selectCity(CITY)
                .acceptCookies();

        searchPage.searchItem(MISSING_ITEM) // Поиск товара
                .checkNoSearchResults(MISSING_ITEM);
    }

    @Test
    @Feature("Корзина")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Удаление товара из корзины")
    @Tag("regression")
    @Tag("cart")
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


