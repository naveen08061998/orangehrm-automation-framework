package com.orangehrm.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.orangehrm.config.ConfigReader;

public class DriverFactory {
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	public static WebDriver getDriver() {
		return driver.get();
	}
	public static WebDriver initializeDriver() {
		String browser = ConfigReader.getBrowser();
		WebDriver webDriver;
		if(browser.equalsIgnoreCase("chrome")) {
			webDriver = new ChromeDriver();
		
			} else if (browser.equalsIgnoreCase("firefox")) {
				webDriver = new FirefoxDriver();
			} else {
			throw new RuntimeException("Unsupported browser: " + browser);
		}
		driver.set(webDriver);
		webDriver.manage().window().maximize();
		return webDriver;
		}
	
	public static void removeDriver() {
		driver.remove();
	}
	
		
	}


