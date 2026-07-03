package setUp;

import config.ConfigReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.remote.RemoteWebDriver;

public abstract class SetupTest {
    protected RemoteWebDriver driver;

    @BeforeEach
    void setUp() {
        String browser = ConfigReader.get("browser");
        driver = WebDriverManager.getDriver(browser,ConfigReader.getBoolean("headless"));

        driver.manage().window().maximize();
        driver.get(ConfigReader.get("website.url"));
    }

    @AfterEach
    void tearDown() {
        WebDriverManager.quitDriver();
    }
}
