package com.orangehrm.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
	private static ExtentReports extent;
	public static ExtentReports getInstance() {
		if(extent == null) {
			ExtentSparkReporter spark = new ExtentSparkReporter("reports/OrangeHRM-ExtentReport.html");
			extent = new ExtentReports();
			extent.attachReporter(spark);
			extent.setSystemInfo("project", "OrangeHRM Automation");
			extent.setSystemInfo("Framework", "Selenium + TestNG");
			extent.setSystemInfo("Language", "Java");
			extent.setSystemInfo("Build Tool", "Maven");
		}
		return extent;
	}

}
