package com.orangehrm.utilities;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.orangehrm.config.ConfigReader;

public class WaitUtils {
	private WebDriverWait wait;
	public WaitUtils(WebDriver driver) {
	this.wait = new WebDriverWait(driver,Duration.ofSeconds(ConfigReader.getExplicitWait()));
	}
	
	public WebElement waitForElementVisible(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
	}
	
	public WebElement waitForElementClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public WebElement waitForElementPresent(By locator) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	public List<WebElement> waitForElementsCount(By locator, int count) {
		return wait.until(ExpectedConditions.numberOfElementsToBe(locator, count));
	}
}
