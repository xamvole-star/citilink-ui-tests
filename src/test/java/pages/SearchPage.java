package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class SearchPage {
    private final SelenideElement
            searchText = $("[name='text']"), // Кнопка поиска товаров на сайте
            searcheResult = $("h1[class = 'Результаты для «'").parent(), // Результаты поиска (шапка)
            productListLayout = $("[data-meta-name='ProductListLayout']"), // Список найденный товаров
            nameSearchedItem = $("[data-meta-name='Snippet__title']"), // Имя найденных товаров
            priceSearchedItem = $("[data-meta-is-total='notTotal']"), // Цена найденных товаров
            addToCart = $("[data-meta-name='Snippet__cart-button']"); // Добавить в корзину

    @Step("Проверка поиска на странице")
    public SearchPage searchItem(String value) {
        searchText.setValue(value).pressEnter();
        return this;

    }

    @Step("проверка фразы поиск для")
    public SearchPage proverkaPoiska(String value) {
        searcheResult.$(byText(value)).shouldBe(visible);

    return this;
    }

    @Step("Проверка найденных товаров")
    public SearchPage searchList(String list) {
        productListLayout.scrollTo();
        return this;
    }


}






