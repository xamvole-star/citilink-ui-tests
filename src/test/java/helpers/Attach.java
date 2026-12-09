package helpers;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import static com.codeborne.selenide.Selenide.sessionId;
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
        URL videoUrl = URI.create(Configuration.remote)
                .resolve("/video/" + videoName)
                .toURL();

        for (int attempt = 1; attempt <= 10; attempt++) {
            HttpURLConnection connection =
                    (HttpURLConnection) videoUrl.openConnection();
            connection.setConnectTimeout(5_000);
            connection.setReadTimeout(30_000);

            try {
                int status = connection.getResponseCode();

                if (status == 200) {
                    try (var stream = connection.getInputStream()) {
                        return stream.readAllBytes();
                    }
                }

                if (status != 404 || attempt == 10) {
                    throw new IOException("HTTP " + status + " при скачивании " + videoUrl);
                }
            } finally {
                connection.disconnect();
            }

            try {
                Thread.sleep(1_000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IOException("Ожидание видео прервано", e);
            }
        }

        throw new IOException("Видео не появилось: " + videoUrl);
    }

    public static URL getVideoUrl() {
        String videoUrl = "https://selenoid.autotests.cloud/video/" + sessionId() + ".mp4";
        try {
            return new URL(videoUrl);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }
}