package com.orangehrm.config;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	
// Final Jenkins automatic polling verification -- second time testing

	private static final Properties properties = new Properties();
	static {
		try {
			InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");
			if(input == null) {
				throw new RuntimeException("config.properties file not found");
			}
			properties.load(input);
		} catch(IOException e) {
			throw new RuntimeException("unable to load config.properties", e);
			
		}
	}
	
	public static String getUrl() {
		return properties.getProperty("url");
	}
	
	public static String getBrowser() {
		return System.getProperty("browser", properties.getProperty("browser"));
	}
	public static int getExplicitWait() {
		return Integer.parseInt(properties.getProperty("explicitWait"));
	}

}
