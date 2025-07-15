package com.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyManager {
	private static PropertyManager instance;
	private static final Object lock = new Object();
	private static String propertyFilePath = System.getProperty("user.dir") + "/src/test/resources/config.properties";
	private static Properties props = new Properties();

	private PropertyManager() {
		try (FileInputStream input = new FileInputStream(propertyFilePath)) {
			props.load(input);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static PropertyManager getInstance() {
		if (instance == null) {
			synchronized (lock) {
				if (instance == null) {
					instance = new PropertyManager();
				}
			}
		}
		return instance;
	}

	public String getProperty(String propertyName) {
		return props.getProperty(propertyName);
	}
}
