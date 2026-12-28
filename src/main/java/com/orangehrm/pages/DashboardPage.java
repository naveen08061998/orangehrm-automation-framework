package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.orangehrm.utilities.WaitUtils;

public class DashboardPage {
	private WebDriver driver;
	private WaitUtils utils;
	private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
	
	public DashboardPage(WebDriver driver) {
		this.driver = driver;
		this.utils = new WaitUtils(driver);
	}


public boolean isDashboardDisplayed() {
	WebElement header = utils.waitForElementVisible(dashboardHeader);
	return header.isDisplayed();
	
}
}

