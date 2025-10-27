package SeleniumTests;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class OpenBrowserTest {

    @Test
    public void openAmazonHomePage() {
        System.setProperty("java.util.logging.config.file", "logging.properties");
        System.setProperty("webdriver.chrome.driver", "C:\\ChromeDriver\\chromedriver.exe");
        System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "off");

        // Optional: Disable notifications and start in incognito
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications", "--incognito");

        ChromeDriver driver = new ChromeDriver(options);
        driver.get("https://www.amazon.com/");

        String title = driver.getTitle();
        System.out.println("Page title: " + title);

        driver.quit();
    }
}
