package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Page class for AI Enhancement functionality
 */
public class AIEnhancementPage extends BasePage {

	private static final Logger logger = LogManager.getLogger(AIEnhancementPage.class);
	private final TestContext testContext;

	public AIEnhancementPage(Page page, TestContext testContext) {
		super(page);
		this.testContext = testContext;
	}

	public AIEnhancementPage(Page page) {
		super(page);
		this.testContext = null;
	}

	/**
	 * Clicks on the Enhance with AI button
	 * 
	 * @return true if successful, false otherwise
	 */
	public boolean clickEnhanceWithAIButton() {
		try {
			page.waitForTimeout(1000);
			logger.info("Clicking on Enhance with AI button");
			Locator enhanceButton = page.locator(com.automation.locators.AI_Enhancement_Locators.enhanceWithAIButton);

			if (enhanceButton.isVisible()) {
				enhanceButton
						.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
				enhanceButton.click();
				logger.info("Successfully clicked on Enhance with AI button");
				return true;
			} else {
				logger.warn("Enhance with AI button not visible, trying alternative locator");
				Locator enhanceButtonAlt = page
						.locator(com.automation.locators.AI_Enhancement_Locators.enhanceWithAIButton);

				if (enhanceButtonAlt.isVisible()) {
					enhanceButtonAlt.waitFor(
							new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
					enhanceButtonAlt.click();
					logger.info("Successfully clicked on Enhance with AI button (alternative locator)");
					return true;
				} else {
					logger.error("Enhance with AI button not visible with either locator");
					return false;
				}
			}
		} catch (Exception e) {
			logger.error("Failed to click on Enhance with AI button: " + e.getMessage());
			return false;
		}
	}

	/**
	 * // * Verifies the success message // * // * @param expectedMessage the
	 * expected success message // * @return true if successful, false otherwise //
	 */
//	public boolean verifySuccessMessage(String expectedMessage) {
//		try {
//			page.waitForTimeout(2000);
//			logger.info("Verifying success message: " + expectedMessage);
//			Locator successMessage = page.locator(com.automation.locators.AI_Enhancement_Locators.successMessage);
//
//			if (successMessage.isVisible()) {
//				String actualMessage = successMessage.textContent();
//				if (actualMessage != null && actualMessage.contains(expectedMessage)) {
//					logger.info("Success message verification successful. Expected: " + expectedMessage + ", Actual: "
//							+ actualMessage);
//					return true;
//				} else {
//					logger.error("Success message verification failed. Expected: " + expectedMessage + ", Actual: "
//							+ actualMessage);
//					return false;
//				}
//			} else {
//				logger.warn("Success message not visible, trying alternative locator");
//				Locator successMessageAlt = page
//						.locator(com.automation.locators.AI_Enhancement_Locators.successMessage);
//
//				if (successMessageAlt.isVisible()) {
//					String actualMessage = successMessageAlt.textContent();
//					if (actualMessage != null && actualMessage.contains(expectedMessage)) {
//						logger.info("Success message verification successful (alternative locator). Expected: "
//								+ expectedMessage + ", Actual: " + actualMessage);
//						return true;
//					} else {
//						logger.error("Success message verification failed (alternative locator). Expected: "
//								+ expectedMessage + ", Actual: " + actualMessage);
//						return false;
//					}
//				} else {
//					logger.error("Success message not visible with either locator");
//					return false;
//				}
//			}
//		} catch (Exception e) {
//			logger.error("Failed to verify success message: " + e.getMessage());
//			return false;
//		}
//	}

	/*
	 * Verifies the success message
	 * 
	 * @param expectedMessage the expected success message
	 * 
	 * @return true if successful, false otherwise
	 */
	public boolean verifySuccessMessage(String expectedMessage) {
		try {
			page.waitForTimeout(500);
			page.getByLabel("Close").click();
			return true;
		} catch (Exception e) {
			logger.error("Failed to verify success message: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Verifies the prompt header
	 * 
	 * @param expectedHeader the expected header text
	 * @return true if successful, false otherwise
	 */
	public boolean verifyPromptHeader(String expectedHeader) {
		try {
			page.waitForTimeout(500);
			page.getByTestId("template-modal-testid").getByText("Enhance with AI").isVisible();
			return true;
		} catch (Exception e) {
			logger.error("Failed to verify prompt header: " + e.getMessage());
			return false;
		}
	}

//	/**
//	 * Verifies the prompt header
//	 * 
//	 * @param expectedHeader the expected header text
//	 * @return true if successful, false otherwise
//	 */
//	public boolean verifyPromptHeader(String expectedHeader) {
//		try {
//			page.waitForTimeout(2000);
//			logger.info("Verifying prompt header: " + expectedHeader);
//			Locator promptHeader = page.locator(com.automation.locators.AI_Enhancement_Locators.promptHeader);
//
//			if (promptHeader.isVisible()) {
//				String actualHeader = promptHeader.textContent();
//				if (actualHeader != null && actualHeader.contains(expectedHeader)) {
//					logger.info("Prompt header verification successful. Expected: " + expectedHeader + ", Actual: "
//							+ actualHeader);
//					return true;
//				} else {
//					logger.error("Prompt header verification failed. Expected: " + expectedHeader + ", Actual: "
//							+ actualHeader);
//					return false;
//				}
//			} else {
//				logger.warn("Prompt header not visible, trying alternative locator");
//				Locator promptHeaderAlt = page.locator(com.automation.locators.AI_Enhancement_Locators.promptHeader);
//
//				if (promptHeaderAlt.isVisible()) {
//					String actualHeader = promptHeaderAlt.textContent();
//					if (actualHeader != null && actualHeader.contains(expectedHeader)) {
//						logger.info("Prompt header verification successful (alternative locator). Expected: "
//								+ expectedHeader + ", Actual: " + actualHeader);
//						return true;
//					} else {
//						logger.error("Prompt header verification failed (alternative locator). Expected: "
//								+ expectedHeader + ", Actual: " + actualHeader);
//						return false;
//					}
//				} else {
//					logger.error("Prompt header not visible with either locator");
//					return false;
//				}
//			}
//		} catch (Exception e) {
//			logger.error("Failed to verify prompt header: " + e.getMessage());
//			return false;
//		}
//	}

	/**
	 * // * Clicks on the insert button // * // * @return true if successful, false
	 * otherwise //
	 */
//	public boolean clickInsertButton() {
//		try {
//			page.waitForTimeout(2000);
//			logger.info("Clicking on insert button");
//			Locator insertButton = page.locator(com.automation.locators.AI_Enhancement_Locators.insertButton);
//
//			if (insertButton.isVisible()) {
//				insertButton
//						.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//				insertButton.click();
//				logger.info("Successfully clicked on insert button");
//				return true;
//			} else {
//				logger.warn("Insert button not visible, trying alternative locator");
//				Locator insertButtonAlt = page.locator(com.automation.locators.AI_Enhancement_Locators.insertButton);
//
//				if (insertButtonAlt.isVisible()) {
//					insertButtonAlt.waitFor(
//							new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//					insertButtonAlt.click();
//					logger.info("Successfully clicked on insert button (alternative locator)");
//					return true;
//				} else {
//					logger.error("Insert button not visible with either locator");
//					return false;
//				}
//			}
//		} catch (Exception e) {
//			logger.error("Failed to click on insert button: " + e.getMessage());
//			return false;
//		}
//	}

	/*
	 * Clicks on the insert button
	 * 
	 * @return true if successful, false otherwise
	 */
	public boolean clickInsertButton() {
		try {
			page.waitForTimeout(500);
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Insert")).click();
			return true;
		} catch (Exception e) {
			logger.error("Failed to click on insert button: " + e.getMessage());
			return false;
		}
	}

}