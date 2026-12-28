package com.orangehrm.tests;
import org.testng.annotations.Test;

import com.orangehrm.config.ConfigReader;
public class DriverFactoryTest extends BaseTest {
	
	@Test
	public void verifyBrowserLaunch() {
		driver.get(ConfigReader.getUrl());
		System.out.println("Page title: " + driver.getTitle());
		
	}

}
