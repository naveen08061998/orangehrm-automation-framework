package com.orangehrm.tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import org.testng.annotations.Listeners;

import com.orangehrm.tests.listeners.RetryAnalyzer;
import com.orangehrm.tests.listeners.TestListener;

@Listeners(com.orangehrm.tests.listeners.TestListener.class)


public class LoginTest extends BaseTest {
	
	@Test(groups = {"regression"})
	public void verifyScreenshotCapture() {
		Assert.fail("Intentional failure to verify screenshot capture");
	}
	
	
	
	@Test(priority = 1,groups = {"smoke", "regression"},retryAnalyzer = RetryAnalyzer.class)
	public void verifyValidLogin() {
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("Admin", "admin123");
		
		
		DashboardPage dashboardPage = new DashboardPage(driver);
		
		Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard is not displayed after login");
		
		System.out.println("Login test executed successfully");
	}
	
	
	
	@Test(priority = 2 ,groups = {"regression"})
	public void verifyEmptyLoginFields() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickLoginButton();
		List<WebElement> requiredMessages = loginPage.getRequiredMessages();
		Assert.assertEquals(requiredMessages.size(),2, "Required messages are not dispayed for both fields");
		for(WebElement message: requiredMessages) {
			Assert.assertEquals(message.getText(), "Required", "Incorrect required message displayed");
		}
		System.out.println("Empty login fields executed successfully");
	}
	
	@DataProvider(name = "loginData") 
	public Object[][] getLoginData() {
		return new Object[][] {
			{"InvalidUser", "WrongPassword"},
			{"Admin", "WrongPassword"},
			{"InvalidUser", "admin123"}
		};
	}
	
	@Test(priority = 3 ,dataProvider =  "loginData", groups = {"regression"})
	public void verifyInvalidLoginWithDataProvider(String username, String password) {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(username, password);
		String actualMessage = loginPage.getLoginErrorMessage();
		Assert.assertEquals(actualMessage, "Invalid credentials", "Incorrect login error message for username: " + username + " and password: " + password);
		System.out.println("Invalid login test executed successfully for username: " + username + " and password: " + password);
		
	}
	
}
