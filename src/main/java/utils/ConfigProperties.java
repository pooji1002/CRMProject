package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigProperties {

	private Properties properties;

	public ConfigProperties() {
		String cpath = "src\\test\\resources\\testdata\\config.properties";
		properties = new Properties();
		try {
			// Load properties from the config file
			FileInputStream configFile = new FileInputStream(cpath);
			properties.load(configFile);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// Method to get the browser name
	public String getBrowserName() {
		return properties.getProperty("browsername");
	}

	// Method to get the application URL
	public String getAppUrl() {
		return properties.getProperty("appurl");
	}

	// Method to get the email
	public String getEmail() {
		return properties.getProperty("email");
	}

	// Method to get the password
	public String getPassword() {
		return properties.getProperty("password");
	}
}
