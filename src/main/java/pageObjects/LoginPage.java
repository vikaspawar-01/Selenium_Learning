package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver)
		{
			this.driver= driver;
			PageFactory.initElements(driver, this);
		}

	//WebElement useremail = driver.findElement(By.id("userEmail"));
	@FindBy(id="userEmail")
	WebElement username;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement submit;
	
	public void loginApp(String email , String Password)
	{
		username.sendKeys(email);
		password.sendKeys(Password);
		submit.click();
	}
	public void Goto()
	{
		driver.get("https://rahulshettyacademy.com/client");
		}
	

}
