package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;

public class InvalidLoginTest extends BaseClass {
	
	@Test
	public void invalidLogin() {
		
		
		LoginPage lp = new LoginPage(driver);
		
		//invalid credentials
		lp.login("student", "wrongpassword");
		
		String actTitle = driver.getTitle();
		String expectedTitle = "Test Login | Practice Test Automation";
		
		Assert.assertEquals(actTitle, expectedTitle);
		
		System.out.println("Invalid Login Test Passed");
	}
	

}
