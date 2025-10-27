package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class AmazonSteps {
    WebDriver driver;

    @Given("I open Amazon HomePage")
    public void i_open_amazon_homepage() {
        System.setProperty("webdriver.chrome.driver", "C:\\ChromeDriver\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications", "--incognito");
        driver = new ChromeDriver(options);
        driver.get("https://www.amazon.com/");
    }

    @Then("I print the page title")
    public void i_print_the_page_title() {
        System.out.println("Amazon Page Title: " + driver.getTitle());
        driver.quit();
    }
}
