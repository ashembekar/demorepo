package pages;

	import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	WebDriver driver;

	// Constructor that will be automatically called as soon as the object of the
	// class is created
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	// Locator for Search
	By searchbox = By.id("twotabsearchtextbox");
	By LoginBtn = By.id("nav-search-submit-button");

	// Method to click button
	public void mysearch() {
		driver.findElement(searchbox).sendKeys("shoes");
		driver.findElement(LoginBtn).click();
	}
}
