package com.automation.config;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.nio.file.Paths;

/**
 * Factory class for creating and managing Playwright instances.
 * This class ensures singleton pattern and proper resource management.
 */
public class PlaywrightFactory {
    private final Logger logger = LogManager.getLogger(PlaywrightFactory.class);
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private final Configuration config = Configuration.getInstance();
    private final Object lock = new Object();
    
    /**
     * Initializes the Playwright instance with thread safety.
     * 
     * @return The Playwright instance
     */
    public Playwright getPlaywright() {
        if (playwright == null) {
            synchronized (lock) {
                if (playwright == null) {
                    logger.info("Initializing Playwright");
                    playwright = Playwright.create();
                }
            }
        }
        return playwright;
    }
    
    /**
     * Creates a browser instance with thread safety.
     * 
     * @param browserType The type of browser to create (chromium, firefox, webkit)
     * @param headless Whether to run in headless mode
     * @return The browser instance
     */
    public Browser getBrowser(String browserType, boolean headless) {
        if (browser == null) {
            synchronized (lock) {
                if (browser == null) {
                    // Use configuration values instead of hardcoded ones
                    String configuredBrowser = config.getBrowser();
                    boolean configuredHeadless = config.getHeadless();
                    boolean slowMo = config.getSlowMo();
                    int slowMoDelay = config.getSlowMoDelay();
                    
                    logger.info("Creating {} browser with headless: {}", configuredBrowser, configuredHeadless);
                    
                    BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                        .setHeadless(configuredHeadless);
                        
                    if (slowMo) {
                        launchOptions.setSlowMo(slowMoDelay);
                    }
                    
                    try {
                        switch (configuredBrowser.toLowerCase()) {
                            case "firefox":
                                browser = getPlaywright().firefox().launch(launchOptions);
                                break;
                            case "webkit":
                                browser = getPlaywright().webkit().launch(launchOptions);
                                break;
                            case "chromium":
                            default:
                                browser = getPlaywright().chromium().launch(launchOptions);
                                break;
                        }
                        logger.info("Browser created successfully: {}", configuredBrowser);
                    } catch (Exception e) {
                        logger.error("Failed to create browser: {}", configuredBrowser, e);
                        throw e;
                    }
                }
            }
        }
        return browser;
    }
    
    /**
     * Creates a new ephemeral browser context for each test (best practice for Playwright automation).
     * @param browserType The type of browser to create (chromium, firefox, webkit)
     * @param headless Whether to run in headless mode
     * @return The browser context
     */
    public BrowserContext getEphemeralContext(String browserType, boolean headless) {
        if (context == null) {
            synchronized (lock) {
                if (context == null) {
                    int viewportWidth = config.getViewportWidth();
                    int viewportHeight = config.getViewportHeight();
                    String userAgent = config.getUserAgent();
                    boolean ignoreHTTPSErrors = config.getIgnoreHTTPSErrors();
                    double deviceScaleFactor = config.getDeviceScaleFactor();
                    boolean videoRecording = config.getVideoRecording();
                    String videoPath = config.getVideoPath();
                    
                    logger.info("Creating ephemeral browser context with viewport: {}x{}", viewportWidth, viewportHeight);
                    
                    // Use existing playwright instance instead of creating new one
                    playwright = getPlaywright();
                    
                    // Use configured browser type and headless setting
                    String configuredBrowser = config.getBrowser();
                    boolean configuredHeadless = config.getHeadless();
                    boolean slowMo = config.getSlowMo();
                    int slowMoDelay = config.getSlowMoDelay();
                    
                    BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                        .setHeadless(configuredHeadless);
                        
                    if (slowMo) {
                        launchOptions.setSlowMo(slowMoDelay);
                    }
                    
                    switch (configuredBrowser.toLowerCase()) {
                        case "firefox":
                            browser = playwright.firefox().launch(launchOptions);
                            break;
                        case "webkit":
                            browser = playwright.webkit().launch(launchOptions);
                            break;
                        case "chromium":
                        default:
                            browser = playwright.chromium().launch(launchOptions);
                            break;
                    }
                    
                    Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                        .setViewportSize(viewportWidth, viewportHeight)
                        .setDeviceScaleFactor(deviceScaleFactor)
                        .setIgnoreHTTPSErrors(ignoreHTTPSErrors)
                        .setUserAgent(userAgent);
                        
                    if (videoRecording) {
                        try {
                            contextOptions.setRecordVideoDir(Paths.get(videoPath));
                            logger.info("Video recording enabled for ephemeral context");
                        } catch (Exception e) {
                            logger.warn("Video recording setup failed for ephemeral context: {}", e.getMessage());
                        }
                    }
                    
                    context = browser.newContext(contextOptions);
                }
            }
        }
        return context;
    }

	/**
	 * Ensures that all required timeouts are set on a page object.
	 * This method can be called on any page to guarantee timeouts are configured.
	 * 
	 * @param page The page object to configure
	 * @return The configured page object
	 */
	public Page ensureTimeoutsSet(Page page) {
		if (page != null) {
			try {
				page.setDefaultTimeout(config.getTimeout());
				page.setDefaultNavigationTimeout(config.getNavigationTimeout());
				logger.info("Ensured timeouts set on page - defaultTimeout: {}, defaultNavigationTimeout: {}", 
					config.getTimeout(), config.getNavigationTimeout());
			} catch (Exception e) {
				logger.error("Failed to set timeouts on page: {}", e.getMessage(), e);
			}
		}
		return page;
	}

	/**
	 * Creates a page instance with thread safety for persistent context.
	 * 
	 * @param context The browser context
	 * @return The page instance
	 */
	public Page getPersistentPage(BrowserContext context) {
		if (page == null) {
			synchronized (lock) {
				if (page == null) {
					logger.info("Creating new page in persistent context");
					try {
						page = context.pages().isEmpty() ? context.newPage() : context.pages().get(0);
						// Use the enhanced timeout setting method
						page = ensureTimeoutsSet(page);
						
						// Add styling and functionality
						page.addStyleTag(new Page.AddStyleTagOptions().setContent(
							"::-webkit-scrollbar { display: block !important; width: 12px !important; }"
						));
						page.evaluate("""
							const drawer = document.querySelector('div.MuiDrawer-root');
							if (drawer) {
								drawer.style.overflow = 'auto';
							}
						""");
						
						logger.info("Page created with configurable timeout and forced scrollbars");
					} catch (Exception e) {
						logger.error("Failed to create page in persistent context", e);
						throw e;
					}
				}
			}
		}
		return page;
	}

    /**
     * Creates a complete Playwright setup with persistent context, browser, and page.
     * 
     * @param browserType The type of browser to create
     * @param headless Whether to run in headless mode
     * @return The page instance
     */
    public Page initializePage(String browserType, boolean headless) {
        logger.info("Initializing page for test");
        context = getEphemeralContext(browserType, headless);
        page = context.newPage();
        // Use the enhanced timeout setting method
        page = ensureTimeoutsSet(page);
        logger.info("Page initialized with enhanced timeout configuration");
        return page;
    }
    
    /**
     * Closes all Playwright resources with proper cleanup.
     */
    public void closePlaywright() {
        logger.info("Closing Playwright resources");
        
        synchronized (lock) {
            try {
                if (page != null) {
                    logger.info("Closing page");
                    page.close();
                    page = null;
                }
                
                if (context != null) {
                    logger.info("Closing context");
                    context.close();
                    context = null;
                }
                
                if (browser != null) {
                    logger.info("Closing browser");
                    browser.close();
                    browser = null;
                }
                
                if (playwright != null) {
                    logger.info("Closing playwright");
                    playwright.close();
                    playwright = null;
                }
                
                logger.info("All Playwright resources closed successfully");
            } catch (Exception e) {
                logger.error("Error during Playwright cleanup", e);
            }
        }
    }
    
    /**
     * Checks if Playwright resources are initialized.
     * 
     * @return true if resources are initialized, false otherwise
     */
    public boolean isInitialized() {
        return playwright != null && browser != null && context != null && page != null;
    }
    
    /**
     * Resets all Playwright resources (useful for testing).
     */
    public void reset() {
        synchronized (lock) {
            closePlaywright();
        }
    }
}
