package com.automation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Configuration {
	private static final Properties properties = new Properties();
	private static final String CONFIG_FILE = "src/test/resources/config.properties";
	private static Configuration instance;

	private Configuration() {
		loadConfig();
	}

	public static Configuration getInstance() {
		if (instance == null) {
			instance = new Configuration();
		}
		return instance;
	}

//	private void loadConfig() {
//		try (FileInputStream input = new FileInputStream(CONFIG_FILE)) {
//			properties.load(input);
//		} catch (IOException e) {
//			throw new RuntimeException("Error loading configuration: " + e.getMessage());
//		}
//	}
	
	private void loadConfig() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties not found in classpath (e.g., src/test/resources)");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file: " + e.getMessage(), e);
        }
    }
	
	public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Missing required config property: " + key);
        }
        return value;
    }
	
//	 // Optional: public fallback method with default value
//    public String getProperty(String key, String defaultValue) {
//        return properties.getProperty(key, defaultValue);
//    }

	public String getBrowser() {
		return getProperty("browser");
	}

	public String getProject() {
		return getProperty("Project");
	}

	public String getUserName() {
		return getProperty("userName");
	}

	public String getPassWord() {
		return getProperty("passWord");
	}

	public String getBaseUrl() {
		return getProperty("url");
	}

	public boolean getHeadless() {
		return Boolean.parseBoolean(getProperty("headless"));
	}

	public int getTimeout() {
		return Integer.parseInt(getProperty("timeout"));
	}

	public int getNavigationTimeout() {
		String navigationTimeoutValue = properties.getProperty("navigationTimeout");
		int timeout;
		if (navigationTimeoutValue != null) {
			timeout = Integer.parseInt(navigationTimeoutValue);
		} else {
			timeout = Integer.parseInt(properties.getProperty("timeout"));
		}
		System.out.println("Navigation timeout config - navigationTimeout: " + navigationTimeoutValue + 
			", fallback timeout: " + properties.getProperty("timeout") + ", final value: " + timeout);
		return timeout;
	}

	// Browser configuration methods
	public int getViewportWidth() {
		return Integer.parseInt(getProperty("viewport.width", "1920"));
	}

	public int getViewportHeight() {
		return Integer.parseInt(getProperty("viewport.height", "1080"));
	}

	public boolean getVideoRecording() {
		return Boolean.parseBoolean(getProperty("videoRecording", "true"));
	}

	public String getVideoPath() {
		return getProperty("videoPath", "test-output/videos");
	}

	public boolean getScreenshotOnFailure() {
		return Boolean.parseBoolean(getProperty("screenshotOnFailure", "true"));
	}

	public String getScreenshotsPath() {
		return getProperty("screenshotsPath", "test-output/screenshots");
	}

	public String getUserAgent() {
		return getProperty("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
	}

	public boolean getIgnoreHTTPSErrors() {
		return Boolean.parseBoolean(getProperty("ignoreHTTPSErrors", "true"));
	}

	public double getDeviceScaleFactor() {
		return Double.parseDouble(getProperty("deviceScaleFactor", "1.0"));
	}

	public boolean getSlowMo() {
		return Boolean.parseBoolean(getProperty("slowMo", "false"));
	}

	public int getSlowMoDelay() {
		return Integer.parseInt(getProperty("slowMoDelay", "100"));
	}

	// TestMo Configuration methods
	/**
	 * Check if TestMo integration is enabled
	 * @return true if TestMo is enabled, false otherwise
	 */
	public boolean isTestMoEnabled() {
		return Boolean.parseBoolean(getProperty("testmo.enabled", "false"));
	}

	/**
	 * Get TestMo cookies from configuration
	 * @return TestMo cookies string
	 */
	public String getTestMoCookies() {
		return getProperty("testmo.cookies", "");
	}

	/**
	 * Check if TestMo cookies are configured
	 * @return true if cookies are configured, false otherwise
	 */
	public boolean hasTestMoCookies() {
		String cookies = getTestMoCookies();
		return cookies != null && !cookies.trim().isEmpty();
	}

	private String getProperty(String key, String defaultValue) {
		return properties.getProperty(key, defaultValue);
	}
}
