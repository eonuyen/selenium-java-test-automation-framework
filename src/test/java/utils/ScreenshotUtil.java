package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.remote.RemoteWebDriver;
import setUp.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtil {

    private static final String SCREENSHOT_DIRECTORY = "target/screenshots/";
    ScreenshotUtil() {

    }


    public static void takeScreenshot(String name) {
        RemoteWebDriver driver = WebDriverManager.getDriver();

        if (driver == null) {
            throw new IllegalStateException("WebDriver is null. Screenshot cannot be taken.");
        }

        try {
            File screenshotFile = driver.getScreenshotAs(OutputType.FILE);

            Path screenshotDirectory = Path.of(SCREENSHOT_DIRECTORY);
            Files.createDirectories(screenshotDirectory);

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

            Path destinationPath = screenshotDirectory.resolve(
                    name + "_" + timestamp + ".png"
            );

            Files.copy(screenshotFile.toPath(), destinationPath);


        } catch (IOException e) {
            throw new RuntimeException("Failed to save screenshot for test: " + name, e);
        }
    }
}
