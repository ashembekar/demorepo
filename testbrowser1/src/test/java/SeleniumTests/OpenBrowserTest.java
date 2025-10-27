package SeleniumTests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class OpenBrowserTest {

	@Test
	@Parameters("browser")
	public void openAmazon(String browser) {

		// Suppress SLF4J info/debug logs
		System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "warn");

		// Suppress ChromeDriver/CDP java.util.logging messages
		java.util.logging.Logger.getLogger("org.openqa.selenium").setLevel(java.util.logging.Level.SEVERE);

		WebDriver driver = null;

		try {
			if (browser.equalsIgnoreCase("chrome")) {
				System.setProperty("webdriver.chrome.driver", "C:\\ChromeDriver\\chromedriver.exe");
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--disable-notifications", "--incognito");
				driver = new ChromeDriver(options);

			} else if (browser.equalsIgnoreCase("firefox")) {
				System.setProperty("webdriver.gecko.driver", "C:\\GeckoDriver\\geckodriver.exe");
				FirefoxOptions options = new FirefoxOptions();
				options.addArguments("-private");
				driver = new FirefoxDriver(options);
			}

			driver.get("https://www.amazon.com/");
			System.out.println(browser + " - Page title: " + driver.getTitle());

		} catch (Exception e) {
			System.err.println(browser + " test failed:");
			e.printStackTrace();
		} finally {
			if (driver != null)
				driver.quit();
		}
	}
}
