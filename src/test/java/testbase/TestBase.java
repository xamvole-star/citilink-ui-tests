package testbase;

import com.codeborne.selenide.Configuration;

import com.codeborne.selenide.WebDriverRunner;
import helpers.Attach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestBase {

    @BeforeAll
    static void SetupBrowser() {
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = true; // для отладки
        Configuration.timeout = 10000;
        Configuration.baseUrl = "https://www.citilink.ru";
        Configuration.pageLoadStrategy = "eager";

//todo разобраться с обходом автоматизации гугла, не достаточно blink, похоже надо задавать браузер итд
        ChromeOptions options = new ChromeOptions(); // создаем новый объект для обхода ботов
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setCapability("webSocketUrl", true);
        Configuration.browserCapabilities = options;

    }
    @AfterEach
    void attachScreenshot() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            Attach.screenshotAs("Состояние страницы в конце теста");
            Attach.pageSource();
            Attach.browserConsoleLogs();
        }
    }

}


