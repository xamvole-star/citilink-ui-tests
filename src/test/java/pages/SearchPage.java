package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class SearchPage {

    private final SelenideElement
            searchText = $("[name='text']"), // Кнопка поиска товаров на сайте
            searchResult = $("h1"), // Результаты поиска (шапка)
            productListLayout = $("[data-meta-name='ProductListLayout']"); // Список найденный товаров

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

    @Step("Нахождение {productItemNumber+1} товра и запись значений цены и названия в переменную с добавлением в корзину ")
    public SearchPage checkSearchList(int productItemNumber) {
        productListLayout.shouldBe(visible); // Проверка загрузки поиска товаров
        productTitles.shouldHave(sizeGreaterThan(0)); // Ожидание загрузки товаров, для исключения ассинхронной загрузки страницы и работы Selenide

        // Вывод всей карточки первого товара в консоль для проверки и отладки

        SelenideElement product = productCards.get(productItemNumber);
        productCards.shouldHave(sizeGreaterThan(0)); // Ожидание загрузки хотя бы одной карточки товаров
        String price = product.$(productPriceSelector).getText();
        System.out.println("Цена за первый товар" + " " + price);

        String name = product.$(productNameSelector).getText();
        System.out.println(("Название первого товара" + " " + name));

        product.$(addToCartSelector)
                .scrollIntoCenter()
                .shouldBe(visible)
                .shouldBe(enabled)
                .hover().click();

        return this;
    }


}






