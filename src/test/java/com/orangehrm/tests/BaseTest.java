package com.orangehrm.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.orangehrm.config.ConfigReader;
import com.orangehrm.driver.DriverFactory;

public class BaseTest {
	protected WebDriver driver;
	
	@BeforeMethod(alwaysRun = true)
	public void setUp() {
		
		driver = DriverFactory.initializeDriver();
		driver.get(ConfigReader.getUrl());
		}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
			driver = null;
		}
		DriverFactory.removeDriver();
	}
	
	

}
