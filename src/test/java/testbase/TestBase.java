package testbase;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import helpers.Attach;
import io.qameta.allure.Epic;
import io.qameta.allure.Owner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Owner("Elovskiy Maxim")
@Epic("Интернет-магазин Ситилинк")
public class TestBase {
    private static final boolean USE_SELENOID = false; // Если false - запускает тест в локальном бразуере, иначе в Selenoid
    private static final DateTimeFormatter VIDEO_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS");
    private String videoName;

    @BeforeAll
    static void SetupBrowser() {
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = false; // для отладки
        Configuration.timeout = 10000;
        Configuration.baseUrl = "https://www.citilink.ru";
        Configuration.pageLoadStrategy = "eager";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");

        if (USE_SELENOID) {
//            Configuration.remote = "http://127.0.0.1:4444/wd/hub"; // запуск на selenid UI
            Configuration.remote = System.getenv().getOrDefault("SELENOID_URL", "http://127.0.0.1:4444/wd/hub"); // Если не передано значение SELENOID_URL, используем запуск selenid UI
            Configuration.browserVersion = "158.0";
            Configuration.holdBrowserOpen = false;
            options.setCapability("webSocketUrl", false);
        } else {
            Configuration.remote = null;
            Configuration.browserVersion = "";
            options.setCapability("webSocketUrl", true);
        }
        Configuration.browserCapabilities = options;
    }

    @AfterEach
    void attachScreenshot() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            try {
                Attach.screenshotAs("Состояние страницы в конце теста");
                Attach.pageSource();
                Attach.browserConsoleLogs();
            } finally {
                if (USE_SELENOID) {
                    Selenide.closeWebDriver();
                    try {
                        Attach.addVideo(videoName);
                    } catch (IOException e) {
                        System.err.println("Не удалось скачать видео " + videoName + ": " + e.getMessage());
                    }
                }
            }
        }
    }

    @BeforeEach
    void configureVideo(TestInfo testInfo) {
        if (USE_SELENOID) {
            String testName = testInfo.getTestMethod().orElseThrow().getName();
            String startTime = LocalDateTime.now().format(VIDEO_DATE_FORMAT);
            videoName = startTime + "_" + testName + ".mp4";

            Configuration.browserCapabilities.setCapability("selenoid:options", Map.of(
                    "enableVNC", true,
                    "enableVideo", true,
                    "videoName", videoName
            ));
            System.out.println("Видео теста: http://127.0.0.1:4444/video/" + videoName);
        }
    }
}
