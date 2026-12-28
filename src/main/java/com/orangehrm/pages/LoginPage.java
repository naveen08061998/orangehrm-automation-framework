package com.orangehrm.pages;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.orangehrm.utilities.WaitUtils;

public class LoginPage {
	private WebDriver driver;
	private WaitUtils utils;
	private By usernameField = By.name("username");
	private By passwordField = By.name("password");
	private By loginButton = By.cssSelector("button[type='submit']");
	private By errorMessage = By.cssSelector("p.oxd-alert-content-text");
	private By requiredMessages = By.cssSelector("span.oxd-input-field-error-message");
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.utils = new WaitUtils(driver);
	}
	
	public void enterUsername(String username) {
		WebElement usernameInput = utils.waitForElementVisible(usernameField);
		usernameInput.clear();
		usernameInput.sendKeys(username);
	}
	
	public void enterPassword(String password) {
		WebElement passwordInput = utils.waitForElementVisible(passwordField);
		passwordInput.clear();
		passwordInput.sendKeys(password);
	}
	
	public void clickLoginButton() {
		WebElement loginBtn = utils.waitForElementClickable(loginButton);
		loginBtn.click();
	}
	
	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLoginButton();
	}
		
	public String getLoginErrorMessage() {
		WebElement error = utils.waitForElementVisible(errorMessage);
		return error.getText();
	}
	
	public List<WebElement> getRequiredMessages() {
		return utils.waitForElementsCount(requiredMessages, 2);
		
	}
	}
	
	

