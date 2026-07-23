package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	//constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	//Locators 
	By username = By.id("username");
	By password = By.id("password");
	By submitBtn = By.id("submit");
	
	//methods 
	public void enterUsername (String uname) {
		driver.findElement(username).sendKeys(uname);
	}
	
	public void enterPassword (String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
	
	public void clickLogin() {
		driver.findElement(submitBtn).click();
	}
	
	public void login(String uname, String pwd) {
		enterUsername(uname);
		enterPassword(pwd);
		clickLogin();
	}
 
}
