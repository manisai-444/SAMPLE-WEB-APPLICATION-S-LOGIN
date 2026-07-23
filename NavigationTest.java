package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.DashboardPage;
import pages.LoginPage;

public class NavigationTest extends BaseClass {
	
	
	@Test
	public void logoutTest() {
		
		//login
		LoginPage lp = new LoginPage(driver);
		lp.login("student", "Password123");
		
		//dashboard
		DashboardPage dp =  new DashboardPage(driver);
		
		//verify login
		Assert.assertEquals(dp.getSuccessMessage(), "Logged In Successfully");
		
		//logout
		dp.clickLogout();
		
		//verify login page
		Assert.assertEquals(driver.getTitle(), 
				"Test Login | Practice Test Automation");

		System.out.println("Navigation Test Passed");
	
	}


}
