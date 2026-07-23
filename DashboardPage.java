package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
	
	WebDriver driver;
	
	public DashboardPage(WebDriver driver) {
		this.driver=driver;
	}
	
	//locators
	By successMessage = By.tagName("h1");
	By logoutButton = By.linkText("Log out");
	
	//get success message
	public String getSuccessMessage() {
		return driver.findElement(successMessage).getText();
		
	}
	
	//click logout 
	public void clickLogout() {
		driver.findElement(logoutButton).click();
	}

}
