package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.IOException;
import org.apache.batik.transcoder.TranscoderException;
import com.aspose.ocr.AsposeOCRException;
import com.automation.config.Configuration;
import com.automation.locators.Login;
import com.automation.utils.CaptchaReader;

/**
 * Page object for the login page. This class handles all interactions with the
 * login page.
 */
public class LoginPage extends BasePage {
	private static final Logger logger = LogManager.getLogger(LoginPage.class);

	/**
	 * Constructor for the LoginPage.
	 * 
	 * @param page The Playwright Page instance
	 */
	public LoginPage(Page page) {
		super(page);
		logger.info("LoginPage initialized with Page instance");
	}

	/**
	 * Navigates to the login page.
	 */
	public void navigateToLoginPage() {
		logger.info("Navigating to login page");
		String loginUrl = Configuration.getInstance().getProperty("url");
		logger.info("Login URL: {}", loginUrl);
		try {
			page.navigate(loginUrl);
			page.waitForLoadState();
			logger.info("Successfully navigated to login page");
			logger.info("Current page URL after navigation: {}", page.url());
		} catch (Exception e) {
			logger.error("Failed to navigate to login page: {}", e.getMessage());
			throw new RuntimeException("Failed to navigate to login page", e);
		}
	}

	/**
	 * Login with the given username and password.
	 * 
	 * @param username The username to use
	 * @param password The password to use
	 * @throws IOException          If there is an I/O error
	 * @throws TranscoderException  If there is a transcoder error
	 * @throws AsposeOCRException   If there is an OCR error
	 * @throws InterruptedException If the thread is interrupted
	 */
	public void login(String username, String password)
			throws IOException, TranscoderException, AsposeOCRException, InterruptedException {
		logger.info("Starting login process for user: {}", username);
		navigateToLoginPage();
		int retryCount = 0;
		boolean isCaptchaError = false;
		do {
			logger.info("Login attempt: {}", retryCount + 1);
			loginActivate(username, password);
			// Wait for either the dashboard (success) or captcha error (failure)
			try {
				page.waitForSelector("//span[@id='error-element-captcha']",
						new Page.WaitForSelectorOptions().setTimeout(5000));
			} catch (Exception e) {
				logger.warn("Timeout waiting for dashboard or captcha error: {}", e.getMessage());
			}
			// Check for CAPTCHA error
			isCaptchaError = page.locator("//span[@id='error-element-captcha']").isVisible();
			if (isCaptchaError) {
				logger.info("CAPTCHA error detected, retrying login attempt: {}", retryCount + 1);
				page.waitForTimeout(2000);
				// If CAPTCHA error persists, try to solve it again
				if (isCaptchaVisible()) {
					logger.info("Attempting to solve CAPTCHA again");
					solveCaptcha();
				}
			}
			retryCount++;
		} while (isCaptchaError && retryCount < 10);

		if (isCaptchaError) {
			logger.error("CAPTCHA error persists after {} retries", retryCount);
			throw new RuntimeException("Failed to login due to persistent CAPTCHA errors");
		} else {
			logger.info("Login successful after {} attempts", retryCount);
		}

		String env = Configuration.getInstance().getProperty("Env");
		logger.info("Loaded Env: '{}'", env);
		if ("Prod".equalsIgnoreCase(env != null ? env.trim() : "")) {
			logger.info("Environment is Prod — selecting organization...");
			selectOrganisation();
		} else {
			logger.info("Environment is not Prod. Skipping organization selection.");
		}

		changingProject(Configuration.getInstance().getProperty("projectname"));
		page.waitForLoadState();
		logger.info("Login process completed");
		page.waitForTimeout(5000);
	}
	
	/**
	 * Login with the given username and password.
	 * 
	 * @param username The username to use
	 * @param password The password to use
	 * @throws IOException          If there is an I/O error
	 * @throws TranscoderException  If there is a transcoder error
	 * @throws AsposeOCRException   If there is an OCR error
	 * @throws InterruptedException If the thread is interrupted
	 */
	public void loginMod(String username, String password,String project)
			throws IOException, TranscoderException, AsposeOCRException, InterruptedException {
		logger.info("Starting login process for user: {}", username);
		navigateToLoginPage();
		int retryCount = 0;
		boolean isCaptchaError = false;
		do {
			logger.info("Login attempt: {}", retryCount + 1);
			loginActivate(username, password);
			// Wait for either the dashboard (success) or captcha error (failure)
			try {
				page.waitForSelector("//span[@id='error-element-captcha']",
						new Page.WaitForSelectorOptions().setTimeout(5000));
			} catch (Exception e) {
				logger.warn("Timeout waiting for dashboard or captcha error: {}", e.getMessage());
			}
			// Check for CAPTCHA error
			isCaptchaError = page.locator("//span[@id='error-element-captcha']").isVisible();
			if (isCaptchaError) {
				logger.info("CAPTCHA error detected, retrying login attempt: {}", retryCount + 1);
				page.waitForTimeout(2000);
				// If CAPTCHA error persists, try to solve it again
				if (isCaptchaVisible()) {
					logger.info("Attempting to solve CAPTCHA again");
					solveCaptcha();
				}
			}
			retryCount++;
		} while (isCaptchaError && retryCount < 10);

		if (isCaptchaError) {
			logger.error("CAPTCHA error persists after {} retries", retryCount);
			throw new RuntimeException("Failed to login due to persistent CAPTCHA errors");
		} else {
			logger.info("Login successful after {} attempts", retryCount);
		}

		String env = Configuration.getInstance().getProperty("Env");
		logger.info("Loaded Env: '{}'", env);
		if ("Prod".equalsIgnoreCase(env != null ? env.trim() : "")) {
			logger.info("Environment is Prod — selecting organization...");
			selectOrganisation();
		} else {
			logger.info("Environment is not Prod. Skipping organization selection.");
		}

		changingProject(project);
		page.waitForLoadState();
		logger.info("Login process completed");
		page.waitForTimeout(5000);
	}

	public void loginActivate(String email, String password)
			throws InterruptedException, TranscoderException, IOException, AsposeOCRException {

		// Clear and type into email field
		page.locator(Login.unified_Email_Field).fill("");
		page.locator(Login.unified_Email_Field).fill(email);

		// Clear and type into password field
		page.locator(Login.unified_Password_Field).fill("");
		page.locator(Login.unified_Password_Field).fill(password);

		// Handle CAPTCHA if present
		try {
			// Check if CAPTCHA image is visible
			Locator captchaImage = page.locator(Login.capcha_Src_Xpath);
			if (captchaImage.isVisible()) {
				logger.info("CAPTCHA detected, attempting to solve");

				// Wait for CAPTCHA image to be fully loaded
				page.waitForSelector(Login.capcha_Src_Xpath, new Page.WaitForSelectorOptions().setTimeout(5000));

				// Get CAPTCHA image src
				String srcValue = captchaImage.getAttribute("src");
				logger.info("Captcha image src: {}", srcValue);

				if (srcValue != null && !srcValue.isEmpty()) {
					// Read captcha text and enter it
					String captchaText = CaptchaReader.getImageText(srcValue);
					logger.info("CAPTCHA text read: {}", captchaText);

					// Clear and fill CAPTCHA text box
					page.locator(Login.unified_Login_Captcha_Text_Box).fill("");
					page.locator(Login.unified_Login_Captcha_Text_Box).fill(captchaText);

					logger.info("CAPTCHA text entered successfully");
				} else {
					logger.warn("CAPTCHA image src is null or empty");
				}
			} else {
				logger.info("No CAPTCHA detected, proceeding with login");
			}
		} catch (Exception e) {
			logger.error("Error handling CAPTCHA: {}", e.getMessage());
			// Continue with login even if CAPTCHA handling fails
		}

		// Click login button
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
		logger.info("Login button clicked");
	}

	public void selectOrganisation() {
		click(Login.prod_Sanity);
		System.out.println("Success !!!!! choosed : Production Sanity");
	}

	public void solveCaptcha() throws TranscoderException, IOException, AsposeOCRException, InterruptedException {
		try {
			// Check if CAPTCHA is visible
			Locator captchaImage = page.locator(Login.capcha_Src_Xpath);
			if (captchaImage.isVisible()) {
				logger.info("CAPTCHA detected, solving...");

				// Wait for CAPTCHA image to be fully loaded
				page.waitForSelector(Login.capcha_Src_Xpath, new Page.WaitForSelectorOptions().setTimeout(5000));

				// Get CAPTCHA image src
				String srcValue = captchaImage.getAttribute("src");
				logger.info("CAPTCHA image src: {}", srcValue);

				if (srcValue != null && !srcValue.isEmpty()) {
					// Read captcha text and enter it
					String captchaText = CaptchaReader.getImageText(srcValue);
					logger.info("CAPTCHA text read: {}", captchaText);

					// Clear and fill CAPTCHA text box
					page.locator(Login.unified_Login_Captcha_Text_Box).fill("");
					page.locator(Login.unified_Login_Captcha_Text_Box).fill(captchaText);

					logger.info("CAPTCHA solved successfully");
				} else {
					logger.warn("CAPTCHA image src is null or empty");
				}
			} else {
				logger.info("No CAPTCHA detected");
			}
		} catch (Exception e) {
			logger.error("Error solving CAPTCHA: {}", e.getMessage());
			throw e;
		}
	}

	public boolean isCaptchaVisible() {
		try {
			Locator captchaImage = page.locator(Login.capcha_Src_Xpath);
			return captchaImage.isVisible();
		} catch (Exception e) {
			logger.debug("Error checking CAPTCHA visibility: {}", e.getMessage());
			return false;
		}
	}

	/**
	 * Check if the login page is displayed.
	 * 
	 * @return true if the login page is displayed, false otherwise
	 */
	public boolean isLoginPageDisplayed() {
		return isVisible(Login.USERNAME_INPUT) && isVisible(Login.PASSWORD_INPUT);
	}

	/**
	 * Get the error message from the login page.
	 * 
	 * @return The error message, or an empty string if no error message is
	 *         displayed
	 */
	public String getErrorMessage() {
		if (isVisible(Login.ERROR_MESSAGE)) {
			return getText(Login.ERROR_MESSAGE);
		}
		return "";
	}

	/**
	 * Logout from the application
	 */
	public void logout() {
		logger.info("Starting logout process");
		try {
			// Click on user avatar/profile icon
			page.locator(Login.logout_Avatar).click();
			logger.info("Clicked on user avatar");

			// Wait for logout menu to appear and click on logout option
			page.locator(Login.logout_Menu).waitFor();
			page.locator(Login.logout_Menu).click();
			logger.info("Clicked on logout menu item");

			// Wait for logout to complete and redirect to login page
			page.waitForLoadState();
			logger.info("Logout completed successfully");

			// Close browser after successful logout
			com.automation.utils.BrowserManager.closeBrowser();
			logger.info("Browser closed after logout");

		} catch (Exception e) {
			logger.error("Failed to logout: {}", e.getMessage());
			throw new RuntimeException("Logout failed", e);
		}
	}
}
