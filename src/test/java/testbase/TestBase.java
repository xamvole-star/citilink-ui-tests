package testbase;

import com.codeborne.selenide.Configuration;
import pages.MainPage;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestBase {

    protected MainPage CitilinkMain = new  MainPage();


    @BeforeAll
    static void SetupBrowser() {
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = true; // для отладки
        Configuration.timeout = 10000;
        Configuration.baseUrl = "https://www.citilink.ru/";
        Configuration.pageLoadStrategy = "eager";

//todo разобраться с обходом автоматизации гугла, не достаточно blink, похоже надо задавать браузер итд
        ChromeOptions options = new ChromeOptions(); // создаем новый объект для обхода ботов
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setCapability("webSocketUrl", false);
        Configuration.browserCapabilities = options;
    }
}
