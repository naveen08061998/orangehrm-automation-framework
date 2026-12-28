package com.orangehrm.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.orangehrm.config.ConfigReader;
import com.orangehrm.driver.DriverFactory;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;

public class DependencyTest {
	
	WebDriver driver;
	
	@BeforeClass
	public void setup() {
		driver = DriverFactory.initializeDriver();
		driver.get(ConfigReader.getUrl());
	}
	
	
	@Test
	public void loginTest() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("Admin", "admin123");
		System.out.println("Login test executed successfully");
		
	}
	
	@Test(dependsOnMethods = {"loginTest"}) 
	public void dashboardTest() {
		DashboardPage dashboardPage = new DashboardPage(driver);
		Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard is not displayed");
		System.out.println("Dashboard test executed successfully");
	}
	
	@AfterClass(alwaysRun = true) 
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
			driver= null;
		}
	}

}
