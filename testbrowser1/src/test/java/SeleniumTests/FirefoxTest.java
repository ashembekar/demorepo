package SeleniumTests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxTest {
    public static void main(String[] args) {
        System.setProperty("webdriver.gecko.driver", "C:\\GeckoDriver\\geckodriver.exe");
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("-private");
        WebDriver driver = new FirefoxDriver(options);
        driver.get("https://www.amazon.com/");
        System.out.println("Title: " + driver.getTitle());
        driver.quit();
    }
}
