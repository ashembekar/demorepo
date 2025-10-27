package testcase;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;

 
public class Search_TC1 {
 
 public static void main(String[] args) throws InterruptedException {

 System.setProperty("webdriver.chrome.driver","C:\\ChromeDriver\\chromedriver.exe");
 WebDriver driver = new ChromeDriver();
 driver.get("https://www.amazon.in/");
 
 Thread.sleep(4000);
 //Creating object of home page
 HomePage home = new pages.HomePage(driver);
 
 //Search
 home.mysearch();
 Thread.sleep(3000);
 
 
 //Capture the page heading and print on console
 System.out.println(driver.getTitle());
 
               //Close browser instance
               driver.quit();
 }
 
}