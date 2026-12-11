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
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.IOException;
import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Owner("Elovskiy Maxim")
@Epic("Интернет-магазин Ситилинк")
public class TestBase {

    private static final DateTimeFormatter VIDEO_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS");

    private static boolean useSelenoid;
    private String videoName;

    @BeforeAll
    static void setupBrowser() {

        // Основные настройки браузера
        Configuration.browser = System.getProperty("browser", "chrome");
        Configuration.browserSize = System.getProperty("browserSize", "1920x1080");
        Configuration.browserVersion = System.getProperty("browserVersion", "");
        Configuration.holdBrowserOpen = false;
        Configuration.timeout = 10000;
        Configuration.baseUrl = "https://www.citilink.ru";
        Configuration.pageLoadStrategy = "eager";

        // Определение локального или удалённого запуска
        String remote = System.getProperty(
                "remote", System.getenv().getOrDefault("SELENOID_URL", "")
        );

        useSelenoid = !remote.isBlank();

        Configuration.remote = useSelenoid ? remote : null;

        // Версии браузеров для Selenoid по умолчанию
        if (useSelenoid && Configuration.browserVersion.isBlank()) {
            Configuration.browserVersion =
                    Configuration.browser.equals("firefox") ? "125.0" : "158.0";
        }

        // Настройки выбранного браузера
        MutableCapabilities options;

        if (Configuration.browser.equals("chrome")) {
            ChromeOptions chromeOptions = new ChromeOptions();

            chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
            chromeOptions.setCapability("webSocketUrl", !useSelenoid);

            options = chromeOptions;

        } else if (Configuration.browser.equals("firefox")) {
            options = new FirefoxOptions();

        } else {
            throw new IllegalArgumentException(
                    "Неподдерживаемый браузер: " + Configuration.browser
            );
        }

        Configuration.browserCapabilities = options;

        System.out.println("Браузер: " + Configuration.browser);
        System.out.println("Версия браузера: " + Configuration.browserVersion);
        System.out.println("Разрешение: " + Configuration.browserSize);
        System.out.println("Удалённый запуск: " + useSelenoid);
    }

    // Настройка видеозаписи перед каждым тестом
    @BeforeEach
    void configureVideo(TestInfo testInfo) {

        if (useSelenoid) {

            String testName = testInfo.getTestMethod().orElseThrow().getName();
            String startTime = LocalDateTime.now().format(VIDEO_DATE_FORMAT);

            videoName = startTime + "_" + testName + ".mp4";

            Configuration.browserCapabilities.setCapability(
                    "selenoid:options", Map.of(
                            "enableVNC", true,
                            "enableVideo", true,
                            "videoName", videoName
                    )
            );

            System.out.println("Видео теста: " +
                    URI.create(Configuration.remote).resolve("/video/" + videoName));
        }
    }

    // Добавление вложений в Allure после каждого теста
    @AfterEach
    void attachScreenshot() {

        if (WebDriverRunner.hasWebDriverStarted()) {

            try {
                Attach.screenshotAs("Состояние страницы в конце теста");
                Attach.pageSource();

                if (Configuration.browser.equals("chrome")) {
                    Attach.browserConsoleLogs();
                }

            } finally {

                Selenide.closeWebDriver();

                if (useSelenoid) {
                    try {
                        Attach.addVideo(videoName);

                    } catch (IOException e) {
                        System.err.println(
                                "Не удалось скачать видео " +
                                        videoName + ": " + e.getMessage()
                        );
                    }
                }
            }
        }
    }
}