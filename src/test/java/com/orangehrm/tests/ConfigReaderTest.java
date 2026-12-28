package com.orangehrm.tests;

import org.testng.annotations.Test;

import com.orangehrm.config.ConfigReader;

public class ConfigReaderTest {
	
	@Test
	public void verifyConfiguration() {
		System.out.println("URL: " + ConfigReader.getUrl());
		System.out.println("Browser: " + ConfigReader.getBrowser());
		System.out.println("Wait: " + ConfigReader.getExplicitWait());
		
	}

}
