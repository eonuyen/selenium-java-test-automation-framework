package setUp;

import config.ConfigReader;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class WebDriverManager {
    private static final ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<>();

    public static RemoteWebDriver getDriver(String browser,boolean headless) {
        return switch (browser.toLowerCase()) {
            case "chrome" -> {
                ChromeOptions chromeOptions = new ChromeOptions();

                chromeOptions.setExperimentalOption("detach", false);

                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                }
                driver.set(new ChromeDriver(chromeOptions));

                yield driver.get();
            }
            case "firefox" -> {

                driver.set(new FirefoxDriver());
                yield driver.get();
            }
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            try{
                driver.get().quit();
            }
            finally {driver.remove();}
        }
    }

    public static RemoteWebDriver getDriver() {
        return driver.get();
    }
}
