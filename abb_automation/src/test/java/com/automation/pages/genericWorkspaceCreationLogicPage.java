package com.automation.pages;

import java.io.IOException;
import java.util.regex.Pattern;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.automation.config.Configuration;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.generic_Workspace_Creation_Logic_Locators;
import com.automation.utils.Console_8_0_Config;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

public class genericWorkspaceCreationLogicPage extends BasePage {
	private static final Logger logger = LogManager.getLogger(genericWorkspaceCreationLogicPage.class);
	private final TestContext testContext;

	public genericWorkspaceCreationLogicPage(Page page, TestContext testContext) {
		super(page);
		this.testContext = testContext;
	}

	public boolean clicksOnTheCreateWorkspaceButton() {
		try {
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceCreateButton).click();
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceGenericTemplateButton).click();
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameCreationSucessMessage).isDisabled();
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameCreationSucessDescriptionMessage)
					.isDisabled();
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean userCreatesGenericTemplate(String Name) {
		try {
			logger.info("Starting userCreatesGenericTemplate with name: {} in thread: {}", Name,
					Thread.currentThread().getId());

			// Check if testContext is available
			if (testContext == null) {
				logger.error("TestContext is null in userCreatesGenericTemplate");
				return false;
			}

			// Log current shared data before storing
			logger.info("Current shared data keys before storage: {}", testContext.getAllSharedDataKeys());

			String AgenticWorkspaceName = Name + textGenerator();
			testContext.workspaceName = AgenticWorkspaceName;
			logger.info("Generated workspace name: {} for thread: {}", AgenticWorkspaceName,
					Thread.currentThread().getId());

			// Store the workspace name in shared data
			testContext.setSharedData("AIAgenticWorkspaceName", AgenticWorkspaceName);

			// Verify the data was stored correctly
			if (!testContext.hasSharedData("AIAgenticWorkspaceName")) {
				logger.error("Failed to store AIAgenticWorkspaceName in shared data");
				return false;
			}

//			 Log shared data after storage
			logger.info("Shared data keys after storage: {}", testContext.getAllSharedDataKeys());
			logger.info("Successfully stored AIAgenticWorkspaceName: {} in shared data", AgenticWorkspaceName);

			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameFieldEditIcon).click();
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameFieldInputField).click();
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameFieldInputField).fill("");
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameFieldInputField)
					.fill(AgenticWorkspaceName);

			// Retry logic
			boolean successVisible = false;
			int retries = 0;
			final int maxRetries = 10;

			while (retries < maxRetries) {
				page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameEditCheckIcon).click();
				// Small wait to allow message to appear (you can replace with Playwright
				// waitForSelector if needed)
				page.waitForTimeout(1000); // 1 second

				if (elementExistsAndVisible(
						generic_Workspace_Creation_Logic_Locators.workspaceNameCreationSucessMessage)) {
					successVisible = true;
					break;
				}

				if (elementExistsAndVisible("//*[contains(text(),'Error occured. Try again')]")) {
					logger.warn("Retry attempt " + (retries + 1) + ": Error occurred after clicking check icon");
				}

				retries++;
			}

			if (!successVisible) {
				logger.error("Success message not visible after " + maxRetries + " attempts.");
				return false;
			}

			// Confirm success and close the modal
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameCreationSucessDescriptionMessage)
					.isVisible();
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();

			// Final verification of data storage
			logger.info("Final shared data keys: {}", testContext.getAllSharedDataKeys());
			logger.info("Workspace creation completed successfully for thread: {}", Thread.currentThread().getId());
			return true;
		} catch (Exception e) {
			logger.error("Exception in userCreatesGenericTemplate: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean userCreatesGenericTemplate() {
		try {
			String workspaceName = "Auto" + textGenerator();
			// testContext.setSharedData("workspaceName", workspaceName);
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameFieldEditIcon).click();
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameFieldInputField).click();
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameFieldInputField).fill("");
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameFieldInputField)
					.fill(workspaceName);

			// Retry logic
			boolean successVisible = false;
			int retries = 0;
			final int maxRetries = 10;

			while (retries < maxRetries) {
				page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameEditCheckIcon).click();
				// Small wait to allow message to appear (you can replace with Playwright
				// waitForSelector if needed)
				page.waitForTimeout(1000); // 1 second

				if (elementExistsAndVisible(
						generic_Workspace_Creation_Logic_Locators.workspaceNameCreationSucessMessage)) {
					successVisible = true;
					break;
				}

				if (elementExistsAndVisible("//*[contains(text(),'Error occured. Try again')]")) {
					logger.warn("Retry attempt " + (retries + 1) + ": Error occurred after clicking check icon");
				}

				retries++;
			}

			if (!successVisible) {
				logger.error("Success message not visible after " + maxRetries + " attempts.");
				return false;
			}

			// Confirm success and close the modal
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceNameCreationSucessDescriptionMessage)
					.isVisible();
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in userCreatesGenericTemplate: " + e.getMessage(), e);
			return false;
		}
	}

	private boolean elementExistsAndVisible(String testIdOrXPath) {
		try {
			Locator element;

			if (testIdOrXPath.startsWith("//")) {
				// XPath-based selector
				element = page.locator(testIdOrXPath);
			} else {
				// data-testid based selector
				element = page.getByTestId(testIdOrXPath);
			}

			return element.count() > 0 && element.isVisible();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean workspaceContentNavigationCreation(String Name) {
		try {
			createContentTag(Name);
			return true;
		} catch (Exception e) {
			logger.error("Error navigating to content tab '" + Name + "': " + e.getMessage());
			return false;
		}
	}

	public boolean createContentTag(String tagName) {
		try {
			// Click content tab if visible
			Locator contentTab = page.getByText(generic_Workspace_Creation_Logic_Locators.workspaceContentTab);
			if (contentTab.count() > 0 && contentTab.isVisible()) {
				contentTab.click();
			}

			// Open tag dropdown
			page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions()
					.setName(generic_Workspace_Creation_Logic_Locators.workspaceContentSelectTag)).click();

			// Click "Create New Tag" if available
			Locator createNewTagBtn = page
					.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceContentCreateNewContentTag);
			if (createNewTagBtn.count() > 0 && createNewTagBtn.isVisible()) {
				createNewTagBtn.click();
			}
			page.waitForTimeout(500);
			// Click input field if visible
			Locator inputField = page
					.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceContentContentTagInputField);
			if (inputField.count() > 0 && inputField.isVisible()) {
				inputField.click();
			}

			inputField.fill(tagName);

			// Click create button
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.workspaceContentCreateContentTagButton).click();

			page.waitForTimeout(500);

			// Check for success toast and close it
			Locator toastMsg = page.getByTestId(
					generic_Workspace_Creation_Logic_Locators.workspaceContentCreateContentTagSuccessToastMessage);
			if (toastMsg.count() > 0 && toastMsg.isVisible()) {
				page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
			}

			page.waitForTimeout(500);

			// Select the tag again (if needed)
			page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Select Tag " + tagName)).click();
			page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(tagName)).click();
			return true;
		} catch (Exception e) {
			logger.error("[createContentTag] Exception: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean theUserAddsLinkToTheWorkspace(String depth) throws InterruptedException, IOException {
		try {
			if (!workspaceLinks(Console_8_0_Config.url, depth)) {
				return false;
			}
			logger.info("Workspace links added successfully.");
			return true;
		} catch (Exception e) {
			logger.error("Error adding workspace links: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Uses the polling logic implemented in BasePage.workspaceStatusMethod() to
	 * wait until the workspace training finishes and then returns {@code true} only
	 * if the final status equals "Ready" (case-insensitive).
	 */
	public boolean isWorkspaceStatusReady() {
		try {
			String finalStatus = workspaceStatusMethod();
			logger.info("Workspace final status returned from BasePage.workspaceStatusMethod(): {}", finalStatus);
			return "Ready".equalsIgnoreCase(finalStatus);
		} catch (Exception e) {
			logger.error("Error determining workspace status: {}", e.getMessage());
			return false;
		}
	}

	public boolean clickTabByName(String tabName) {
		try {
			page.getByText(tabName, new Page.GetByTextOptions().setExact(true)).click();
			return true;
		} catch (Exception e) {
			System.err.println("Exception while clicking tab: " + tabName);
			e.printStackTrace();
			return false;
		}
	}

	public boolean clickOnGetStartedButton(String button) {
		try {
			page.waitForTimeout(1000);
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(button)).click();
			page.waitForTimeout(1000);
			return true;
		} catch (Exception e) {
			logger.error("Exception while clicking button: {} - {}", button, e.getMessage(), e);
			return false;
		}
	}

	public boolean clickOnRadioButton(String button) {
		try {
			page.waitForTimeout(1000);
			page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName(button)).check();
			page.waitForTimeout(1000);
			return true;
		} catch (Exception e) {
			logger.error("Exception while clicking button: {} - {}", button, e.getMessage(), e);
			return false;
		}
	}

	public boolean loaderShouldBeInVisible() {
		try {
			page.waitForTimeout(1000); // Optional buffer wait before checking

			// Target the 3rd image (4th in 0-based index)
			Locator imageLocator = page.getByRole(AriaRole.IMG).nth(3);

			// Wait until it is detached (removed from the DOM)
			imageLocator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.DETACHED));

			page.waitForTimeout(1000); // Optional buffer wait after

			// If waitFor succeeds, we assume it's hidden
			return true;
		} catch (Exception e) {
			logger.error("Exception while checking loader visibility: {}", e.getMessage(), e);
			return false;
		}
	}

	public boolean clickOnByTestID(String id) {
		try {
			page.waitForTimeout(1000); // optional wait before checking
			page.getByTestId(id).click();
			page.waitForTimeout(1000); // optional wait after checking
			return true;
		} catch (Exception e) {
			logger.error("Exception while checking loader visibility: {}", e.getMessage(), e);
			return false;
		}
	}

	public boolean hoverAddSkillAndVerifyTooltip() {
		try {
			Locator addSkillBtn = page.locator("button:has-text('Add Skill')");

			// Force hover to bypass overlay issue
			addSkillBtn.hover(new Locator.HoverOptions().setForce(true));

			// Wait for tooltip to appear
			Locator tooltip = page.locator("span[aria-label='Max 25 skills allowed']");
			tooltip.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			return tooltip.isVisible();
		} catch (Exception e) {
			System.err.println("Tooltip check failed: " + e.getMessage());
			return false;
		}
	}

	public boolean hoverOnButton() {
		try {
			page.waitForTimeout(1000);
			page.setDefaultNavigationTimeout(30000);
			// page.getByRole(AriaRole.TAB, new
			// Page.GetByRoleOptions().setName("Skills")).click();
			page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Skills")).hover();
			page.waitForTimeout(1000);
			return true;
		} catch (Exception e) {
			logger.error("Exception while clicking button: {} - {}", "Skills", e.getMessage(), e);
			return false;
		}
	}

	public boolean observeOnTheButton(String button) {
		try {
			page.waitForTimeout(1000);
			boolean isEnabled = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(button))
					.isEnabled();
			return isEnabled;
		} catch (Exception e) {
			logger.error("Exception while checking button: {} - {}", button, e.getMessage(), e);
			return false;
		}
	}

	public boolean observeOnTheText(String button) {
		try {
			page.waitForTimeout(1000);
			boolean isVisible = page.getByText(button).isVisible();
			return isVisible;
		} catch (Exception e) {
			logger.error("Exception while checking button: {} - {}", button, e.getMessage(), e);
			return false;
		}
	}

	public String observeTheInvalidSkillNameOnlyAlphanumericAndSpacesAreAllowedTextIsDisplayed() {
		try {
			// Wait for the toast error element to appear
			Locator toast = page.getByTestId("autobot-notification-toast-error-description");
			toast.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			String text = toast.innerText().trim();
			return text;
		} catch (Exception e) {
			logger.error("Exception while checking button: {} - {}", null, e.getMessage(), e);
			return null;
		}
	}

	public boolean observeTheTextIsVisible(String Text) {
		// Locate elements inside the modal
		Locator inputSchema = page.getByTestId("tooleditor-modal-testid").getByText(Text,
				new Locator.GetByTextOptions().setExact(true));
		// Check visibility of both
		boolean isInputVisible = inputSchema.isVisible();
		// Return true only if both are visible
		return isInputVisible;
	}

	public boolean verifyTextIsVisible(String text) {
		Locator inputSchema = page.getByText(text, new Page.GetByTextOptions().setExact(true));
		return inputSchema.count() > 0 && inputSchema.first().isVisible();
	}

	public boolean confirmationPopupIsDisplayed() {
		try {
			page.waitForTimeout(1000);
			page.getByText("You have unsaved changes").isVisible();
			return page.getByText("The changes made will not be").isVisible();
		} catch (Exception e) {
			logger.error("Exception while unsaved popup is visible", e.getMessage(), e);
			return false;
		}
	}

	public boolean navigateToAdmin() {
		try {
			// Navigate to AI Admin
			navigateToBotStudioAiAdmin();
			// Click AI Admin tab/button
			page.locator(Generic_Workspace_Locators.unified_Project_AI_Admin).click();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean settingsSubTab(String Name) {
		try {
			page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(Name)).click();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean navigateToAuditWorkspace() {
		try {
			page.waitForTimeout(2000);
			page.locator("#layout_content_container_id").getByRole(AriaRole.BUTTON)
					.filter(new Locator.FilterOptions().setHasText(Pattern.compile("^$"))).click();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean projectSelection(String project) {
		try {
			page.waitForTimeout(2000);
			projectSelect(project);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean clickOnTheBotStudioMenu() {
		try {
		    page.getByTestId("sidebar-menu-item-BOTS").locator("svg").click();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean clickOnTheAIAdminMenu() {
		try {
			page.getByTestId("sidebar-menu-item-BOTS").locator("div").nth(1).click();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean UnSavedConfirmationPopUpCloseButton() {
		try {
			page.waitForTimeout(500);
			page.getByTestId("closeIcon-testid").click();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

}
