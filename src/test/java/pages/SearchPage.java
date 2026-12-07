package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class SearchPage {
    private final SelenideElement
            searchText = $("[name='text']"); // Кнопка поиска товаров на сайте

    @Step("Проверка поиска на странице")
    public SearchPage searchItem(String value) {
        searchText.setValue(value).pressEnter();
        return this;

    }

}






