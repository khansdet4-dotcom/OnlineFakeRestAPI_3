package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	Properties properties;
	private static final String CONFIG_FILE_PATH=".\\src\\test\\resources\\config.properties";
	
	public ConfigReader() {
		properties = new Properties();
		
		try(FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH)){
			properties.load(fis);
		}
		catch(IOException e) {
			e.printStackTrace();
			throw new RuntimeException("failed to load config file");
		}
	}
	
	public String getStringProperty(String key) {
		return properties.getProperty(key);
	}
	
	public int getIntProperty(String key) {
		return Integer.parseInt(properties.getProperty(key));
	}
}
