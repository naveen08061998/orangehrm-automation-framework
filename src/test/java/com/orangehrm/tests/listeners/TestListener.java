package com.orangehrm.tests.listeners;

import java.io.File;
import org.openqa.selenium.OutputType;
import org.testng.ITestContext;
import org.testng.ITestListener;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.orangehrm.driver.DriverFactory;
import org.testng.ITestResult;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.orangehrm.reports.ExtentReportManager;

public class TestListener implements ITestListener, ISuiteListener {
	private ExtentReports extent = ExtentReportManager.getInstance();
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	
	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
		test.set(extentTest);
		System.out.println("TEST STARTED: " + result.getName());
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().pass("Test Passed");
		System.out.println("TEST PASSED: " + result.getName());
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		test.get().fail(result.getThrowable());
		WebDriver driver = DriverFactory.getDriver();
		if(driver!=null) {
			try {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			File folder = new File("screenshots");
			if(!folder.exists()) {
				folder.mkdirs();
			}
			String timestamp = new  SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
			File destination = new File(folder, result.getName() + "_" + timestamp + ".png");
			Files.copy(screenshot.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
					
			System.out.println("Screenshot saved: " + destination.getAbsolutePath());
			test.get().addScreenCaptureFromPath(destination.getAbsolutePath());
			} catch(Exception e) {
				e.printStackTrace();
			}
		}
		
		System.out.println("TEST FAILED: " + result.getName());
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		test.get().skip(result.getThrowable());
		System.out.println("TEST SKIPPED: " + result.getName());
	}
	
	@Override
	public void onFinish(ISuite suite) {
		extent.flush();
		System.out.println("Extent report flushed after suite completion");
	}
}
