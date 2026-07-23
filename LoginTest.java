package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;
import utilities.ReadConfig;

public class LoginTest extends BaseClass {
	@Test
	public void validLoginTest() throws IOException {
		
		//create object for loginpage
		LoginPage lp = new LoginPage(driver);
		
		ReadConfig rc = new ReadConfig();
		lp.login(rc.getUsername(), rc.getPassword());
		
		//verify login 
		String actualTitle = driver.getTitle();
		String exceptedTitle = "Logged In Successfully | Practice Test Automation";

		Assert.assertEquals(actualTitle, exceptedTitle);
		
		System.out.println("login successful");
	
	
	}

}
