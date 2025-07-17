package com.automation.pages;

import com.automation.locators.QNA_Generator_Locators;
import com.automation.locators.Teach_Screen_Locators;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.nio.file.Paths;

public class QNAGenerationPage extends BasePage {
	private static final Logger logger = LogManager.getLogger(QNAGenerationPage.class);
	private final TestContext testContext;
	private final GenericWorkspacePage workspacePage;

	public QNAGenerationPage(TestContext testContext) {
		super(testContext.getPage());
		this.testContext = testContext;
		this.workspacePage = new GenericWorkspacePage(testContext.getPage(), testContext);
	}

	public boolean clickUploadQuestionsButton() {
		try {
			logger.info("Clicking Upload Questions button");
			// Wait up to 10 seconds for the button to be visible
			page.waitForSelector(QNA_Generator_Locators.uploadQuestionsButton, new Page.WaitForSelectorOptions()
					.setState(com.microsoft.playwright.options.WaitForSelectorState.VISIBLE).setTimeout(10000));
			return clickIfVisible(QNA_Generator_Locators.uploadQuestionsButton);
		} catch (Exception e) {
			logger.error("Failed to click Upload Questions button", e);
			return false;
		}
	}

	public boolean clickSelectContentTag() {
		try {
			logger.info("Clicking Select Content Tag dropdown");
			return clickIfVisible(QNA_Generator_Locators.selectContentTag);
		} catch (Exception e) {
			logger.error("Failed to click Select Content Tag", e);
			return false;
		}
	}

	public boolean selectContentTag(String tagName) {
		try {
			logger.info("Selecting content tag: {}", tagName);
			clickIfVisible(QNA_Generator_Locators.selectContentTag);
			String tagXpath = String.format("//li[contains(text(),'%s')]", tagName);
			return clickIfVisible(tagXpath);
		} catch (Exception e) {
			logger.error("Failed to select content tag: {}", tagName, e);
			return false;
		}
	}

	public boolean uploadQuestionFile(String filePath) {
		try {
			logger.info("Uploading question file: {}", filePath);
			page.setInputFiles(QNA_Generator_Locators.uploadQuestionField, Paths.get(filePath));
			return true;
		} catch (Exception e) {
			logger.error("Failed to upload question file", e);
			return false;
		}
	}

	public boolean isFileUploadSuccessMessageVisible() {
		try {
			logger.info("Checking for file upload success message");
			return isDisplayed(QNA_Generator_Locators.successMessageAfterFileUpload);
		} catch (Exception e) {
			logger.error("Failed to check file upload success message", e);
			return false;
		}
	}

	public boolean clickGenerateButton() {
		try {
			logger.info("Clicking Generate button");
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Generate")).click();
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
			return true;
		} catch (Exception e) {
			logger.error("Failed to click Generate button", e);
			return false;
		}
	}

	/*
	 * Wait for
	 * 
	 * an element to become
	 * 
	 * invisible (not visible or detached from the DOM).
	 *
	 * @param xpathLocator XPath of the element to wait for
	 * 
	 * @return true if the element becomes invisible within the timeout, false
	 * otherwise
	 */

	public boolean waitForElementInvisible(String xpathLocator) {
		Locator locator = page.locator("xpath=" + xpathLocator);
		try {
			// Wait until the element is either hidden or detached
			locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN)
					.setTimeout(DEFAULT_TIMEOUT * 40000)); // Convert to milliseconds
			return true;
		} catch (PlaywrightException e) {
			if (e.getMessage().contains("Timeout")) {
				return false;
			}
			throw e; // Unexpected error
		}
	}
	
	public boolean isQNAGenerateProgressLoaderVisible() {
		try {
			logger.info("Checking for QNA Generate Progress Loader visibility");
			
			// Optional wait for short pause (only if truly needed)
			page.waitForTimeout(3000); 
			// Get the locator
			Locator loader = page.locator(QNA_Generator_Locators.QNAGenerateProgressLoader);
			
			// Check if it's visible
			boolean isVisible = loader.isVisible();
			
			logger.info("QNA Generate Progress Loader visible: " + isVisible);
			return isVisible;
		} catch (Exception e) {
			logger.error("Failed to check QNA Generate Progress Loader visibility", e);
			return false;
		}
	}
}