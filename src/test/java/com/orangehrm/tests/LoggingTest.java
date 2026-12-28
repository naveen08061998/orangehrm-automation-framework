package com.orangehrm.tests;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

public class LoggingTest {
	private static final Logger logger = LoggerFactory.getLogger(LoggingTest.class);
	
	@Test
	public void verifyLogging() {
		logger.info("OrangeHRM automation framework started");
		logger.warn("This is a warning message");
		logger.error("This is an error message");
		
	}

}
