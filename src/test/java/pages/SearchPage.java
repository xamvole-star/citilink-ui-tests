package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class SearchPage {
    private final SelenideElement
            searchText = $("[name='text']"), // Кнопка поиска товаров на сайте
            searcheResult = $("h1"), // Результаты поиска (шапка)
            productListLayout = $("[data-meta-name='ProductListLayout']"), // Список найденный товаров
            nameSearchedItem = $("[data-meta-name='Snippet__title']"), // Имя найденных товаров
            priceSearchedItem = $("[data-meta-is-total='notTotal']"), // Цена найденных товаров
            addToCart = $("[data-meta-name='Snippet__cart-button']"); // Добавить в корзину

    private final ElementsCollection productTitles = // Коллекция названий товаров
            productListLayout.$$("[data-meta-name='Snippet__title']");

    @Step("Проверка поиска на странице")
    public SearchPage searchItem(String value) {
        searchText.setValue(value).pressEnter();
        return this;

    }

    @Step("Проверка результатов поиска: {value}")
    public SearchPage checkSearchResult(String value) {
        searcheResult.shouldBe(visible).shouldHave(text(value));
        return this;
    }

    @Step("Проверка найденных товаров")
    public SearchPage CheakSearchList() {
        productListLayout.shouldBe(visible);
        int col = productTitles.size();
        System.out.println("Количество элементов" + " " + col);
        productTitles.get(12).scrollTo();
        int col2 = productTitles.size();
        System.out.println("Количество элементов после прокручивания" + " " + col2);
        return this;
    }


}






