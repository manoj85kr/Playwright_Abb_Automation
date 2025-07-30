package com.automation.utils;

import com.automation.config.Configuration;
import com.microsoft.playwright.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.awt.*;
import java.nio.file.Paths;

public class BrowserManager {
	private static final Logger logger = LogManager.getLogger(BrowserManager.class);
	private static final ThreadLocal<Browser> browser = new ThreadLocal<>();
	private static final ThreadLocal<BrowserContext> context = new ThreadLocal<>();
	private static final ThreadLocal<Page> page = new ThreadLocal<>();
	private static Playwright playwright;
	private static final Configuration config = Configuration.getInstance();

	/**
	 * Creates a new browser page if one doesn't exist
	 *
	 * @return The current Playwright Page
	 */
	public static Page createPage() {
		if (playwright == null) {
			playwright = Playwright.create();
			logger.info("Playwright instance created");
		}

		if (browser.get() == null) {
			browser.set(createBrowser());
			logger.info("Browser instance created");
		}

		if (context.get() == null) {
			context.set(createContext());
			logger.info("Browser context created");
		}

		if (page.get() == null) {
			page.set(context.get().newPage());
			page.get().setDefaultTimeout(config.getTimeout());

			// Ensure zoom is set to 100% for consistent rendering
			page.get().evaluate("document.body.style.zoom = '100%';");

			logger.info("New page created with configurable viewport");
		}

		return page.get();
	}

	public static Page getPage() {
		if (page.get() == null) {
			return createPage();
		}
		return page.get();
	}

	public static Page getCurrentPage() {
		return page.get();
	}

	private static Browser createBrowser() {
		String browserType = config.getBrowser();
		boolean headless = config.getHeadless();
		boolean slowMo = config.getSlowMo();
		int slowMoDelay = config.getSlowMoDelay();
		
		logger.info("Creating {} browser with headless mode: {}", browserType, headless);
		
		BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
			.setHeadless(headless);
			
		if (slowMo) {
			launchOptions.setSlowMo(slowMoDelay);
		}
		
		switch (browserType.toLowerCase()) {
			case "firefox":
				return playwright.firefox().launch(launchOptions);
			case "webkit":
				return playwright.webkit().launch(launchOptions);
			case "chromium":
			default:
				return playwright.chromium().launch(launchOptions);
		}
	}

	public static BrowserContext createContext() {
		int viewportWidth = config.getViewportWidth();
		int viewportHeight = config.getViewportHeight();
		boolean videoRecording = config.getVideoRecording();
		String videoPath = config.getVideoPath();
		String userAgent = config.getUserAgent();
		boolean ignoreHTTPSErrors = config.getIgnoreHTTPSErrors();
		double deviceScaleFactor = config.getDeviceScaleFactor();

		logger.info("Creating browser context with viewport: {}x{}", viewportWidth, viewportHeight);

		Browser.NewContextOptions options = new Browser.NewContextOptions()
			.setViewportSize(viewportWidth, viewportHeight)
			.setScreenSize(viewportWidth, viewportHeight)
			.setDeviceScaleFactor(deviceScaleFactor)
			.setUserAgent(userAgent)
			.setIgnoreHTTPSErrors(ignoreHTTPSErrors);

		if (videoRecording) {
			try {
				options.setRecordVideoDir(Paths.get(videoPath));
				logger.info("Video recording enabled with path: {}", videoPath);
			} catch (Exception e) {
				logger.warn("Video recording setup failed: {}", e.getMessage());
			}
		}

		return browser.get().newContext(options);
	}

	public static void closeBrowser() {
		logger.info("Closing browser resources");
		try {
			if (page.get() != null) {
				page.get().close();
				page.remove();
				logger.info("Page closed");
			}

			if (context.get() != null) {
				context.get().close();
				context.remove();
				logger.info("Context closed");
			}

			if (browser.get() != null) {
				browser.get().close();
				browser.remove();
				logger.info("Browser closed");
			}

			if (playwright != null) {
				playwright.close();
				playwright = null;
				logger.info("Playwright closed");
			}
		} catch (Exception e) {
			logger.error("Error closing browser resources", e);
		}
	}
}