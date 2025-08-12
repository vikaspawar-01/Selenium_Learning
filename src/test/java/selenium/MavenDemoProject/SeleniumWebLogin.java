package selenium.MavenDemoProject;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LoginPage;

public class SeleniumWebLogin {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		LoginPage lpage = new LoginPage(driver);
		lpage.Goto();
		lpage.loginApp("vtester@gmail.com", "Test1234");
		
	List<WebElement> product=driver.findElements(By.cssSelector(".mb-3"));
  WebElement prod=product.stream().filter(products->products.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
  prod.findElement(By.xpath("(//button[contains(text(),'Add To Cart')])[1]")).click();
  driver.findElement(By.xpath("(//button[@routerlink='/dashboard/cart'])[1]")).click();
		/*;
		 * driver.get("https://rahulshettyacademy.com/client");
		 * driver.findElement(By.id("userEmail")).sendKeys("vtester@gmail.com");
		 * driver.findElement(By.id("userPassword")).sendKeys("Test1234");
		 * driver.findElement(By.id("login")).click();
		 */

	}

}
