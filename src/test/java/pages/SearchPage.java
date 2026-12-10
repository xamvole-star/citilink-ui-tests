package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class SearchPage {
    private String productName;
    private String productPrice;

    private final SelenideElement
            searchText = $("[name='text']"), // Кнопка поиска товаров на сайте
            searchResult = $("h1"), // Результаты поиска (шапка)
            productListLayout = $("[data-meta-name='ProductListLayout']"), // Список найденный товаров
            checkCart = $("[data-meta-name='BasketSnippet']"), // Страница загруженной Корзины
            deleteAction = $("[data-meta-name='DeleteAction']"), // Кнопка удаления товаров
            emptyCart = $("[class*='EmptyBasketLayout_Title']"); // Локатор пустой корзины

    private final ElementsCollection
            productTitles = productListLayout.$$("[data-meta-name='Snippet__title']"), // Вся коллекция названий товаров
            productCards = productListLayout.$$("[data-meta-name='ProductVerticalSnippet']"); // Целые карточки товаров

    // CSS-селекторы внутренних элементов карточки
    private final String
            productPriceSelector = "[data-meta-is-total='notTotal']", // Цена найденных товаров
            productNameSelector = "[data-meta-name='Snippet__title']", // Имя найденных товаров
            addToCartSelector = "[data-meta-name='Snippet__cart-button']"; // Добавить в корзину

    @Step("Проверка поиска на странице")
    public SearchPage searchItem(String value) {
        searchText.setValue(value).pressEnter();
        return this;
    }

    @Step("Проверка результатов поиска: {value}")
    public SearchPage checkSearchResult(String value) {
        searchResult.shouldBe(visible).shouldHave(text(value));
        return this;
    }

    @Step("Добавление товар с индексом {productItemNumber} в корзину ")
    public SearchPage addProductToCart(int productItemNumber) {
        productListLayout.shouldBe(visible); // Проверка загрузки поиска товаров
        productTitles.shouldHave(sizeGreaterThan(0)); // Ожидание загрузки товаров, для исключения ассинхронной загрузки страницы и работы Selenide

        SelenideElement product = productCards.get(productItemNumber);
        productCards.shouldHave(sizeGreaterThan(0)); // Ожидание загрузки хотя бы одной карточки товаров

        productPrice = product.$(productPriceSelector).getText();
        productName = product.$(productNameSelector).getText();

        // Добавление товара в Корзину
        product.$(addToCartSelector)
                .scrollIntoCenter()
                .shouldBe(visible)
                .shouldBe(enabled)
                .hover().click();
        return this;
    }

    @Step("Проверка правильности добавления товара в корзину - сравнение цены и названия")
    public SearchPage orderVerification() {
        checkCart.shouldHave(text(productName));
        checkCart.shouldHave(text(productPrice));
        return this;

    }

    @Step("Проверка сообщения об отсутствии товаров по запросу «{value}»")
    public SearchPage checkNoSearchResults(String value) {
        searchResult.shouldBe(visible)
                .shouldHave(exactText("По Вашему запросу «" + value + "» ничего не найдено."));
        return this;
    }

    @Step("Удаление товара из корзины")
    public SearchPage deleteItem() {
        deleteAction.shouldBe(visible).shouldBe(enabled).click();
        return this;
    }

    @Step("Проверка пустой корзины")
    public SearchPage checkEmptyCart() {
        emptyCart.shouldBe(visible).shouldHave(text("В корзине нет товаров"));
        return this;
    }

}






