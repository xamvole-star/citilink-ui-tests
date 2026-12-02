package pages;

import com.codeborne.selenide.SelenideElement;
import testbase.TestBase;

import static com.codeborne.selenide.Selenide.open;

public class  MainPage {

    public MainPage openPage(){
        open("/");
        return this;
    }



}
