package helpers;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static org.openqa.selenium.logging.LogType.BROWSER;

public class Attach {
    @Attachment(value = "{attachName}", type = "image/png")
    public static byte[] screenshotAs(String attachName) {
        return ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value = "Page source", type = "text/plain")
    public static byte[] pageSource() {
        return getWebDriver().getPageSource().getBytes(StandardCharsets.UTF_8);
    }

    @Attachment(value = "{attachName}", type = "text/plain")
    public static String attachAsText(String attachName, String message) {
        return message;
    }

    public static void browserConsoleLogs() {
        attachAsText(
                "Browser console logs",
                String.join("\n", Selenide.getWebDriverLogs(BROWSER))
        );
    }

    @Attachment(value = "Видео теста", type = "video/mp4", fileExtension = ".mp4")
    public static byte[] addVideo(String videoName) throws IOException {
        URL url = URI.create(Configuration.remote).resolve("/video/" + videoName).toURL();

        for (int attempt = 1; ; attempt++) {
            var connection = url.openConnection();
            connection.setConnectTimeout(5_000);
            connection.setReadTimeout(30_000);

            try (var stream = connection.getInputStream()) {
                return stream.readAllBytes();
            } catch (FileNotFoundException e) {
                if (attempt == 10) {
                    throw e;
                }
                Selenide.sleep(1000); // Даём Selenoid время сохранить запись.
            }
        }
    }
}
