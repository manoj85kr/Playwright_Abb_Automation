package com.automation.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.automation.locators.Workspace_Audit_Locators;

import java.util.regex.Pattern;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Page object for Workspace Audit functionality
 */
public class WorkspaceAuditPage extends BasePage {

	private static final Logger logger = LogManager.getLogger(WorkspaceAuditPage.class);
	private final TestContext testContext;

	public WorkspaceAuditPage(Page page, TestContext testContext) {
		super(page);
		this.testContext = testContext;
	}

	public WorkspaceAuditPage(Page page) {
		super(page);
		this.testContext = null;
		logger.info("GenericWorkspacePage initialized with Page instance");
	}

	/*
	 * 
	 * Clicks on the workspace
	 * 
	 * audit icon (tries both primary and alternative locators)
	 * 
	 * @return true if successful, false otherwise
	 */

	public boolean clickWorkspaceAuditIcon() {
		try {
			page.waitForTimeout(1000);
			page.locator("#layout_content_container_id").getByRole(AriaRole.BUTTON)
					.filter(new Locator.FilterOptions().setHasText(Pattern.compile("^$"))).click();
			return true;
		} catch (Exception e) {
			logger.error("Failed to click on workspace audit icon: " + e.getMessage());
			return false;
		}
	}

	/**
	 * // * Clicks on the workspace audit icon (tries both primary and alternative
	 * // * locators) // * // * @return true if successful, false otherwise //
	 */
//	public boolean clickWorkspaceAuditIcon() {
//		try {
//			page.waitForTimeout(1000);
//			logger.info("Clicking on workspace audit icon (primary locator)");
//			Locator auditIcon = page.locator(com.automation.locators.Workspace_Audit_Locators.workspaceAuditIcon);
//
//			if (auditIcon.isVisible()) {
//				auditIcon
//						.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//				auditIcon.click();
//				logger.info("Successfully clicked on workspace audit icon (primary locator)");
//				return true;
//			} else {
//				logger.warn("Workspace audit icon not visible with primary locator. Trying alternative locator...");
//				Locator auditIconAlt = page
//						.locator(com.automation.locators.Workspace_Audit_Locators.workspaceAuditIconAlt);
//				if (auditIconAlt.isVisible()) {
//					auditIconAlt.waitFor(
//							new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//					auditIconAlt.click();
//					logger.info("Successfully clicked on workspace audit icon (alternative locator)");
//					return true;
//				} else {
//					logger.error("Workspace audit icon not visible with either locator.");
//					// Optionally take a screenshot for debugging
//					try {
//						String screenshotPath = "test-output/audit_icon_not_found_" + System.currentTimeMillis()
//								+ ".png";
//						page.screenshot(new Page.ScreenshotOptions().setPath(java.nio.file.Paths.get(screenshotPath)));
//						logger.info("Screenshot taken: " + screenshotPath);
//					} catch (Exception ex) {
//						logger.warn("Failed to take screenshot: " + ex.getMessage());
//					}
//					return false;
//				}
//			}
//		} catch (Exception e) {
//			logger.error("Failed to click on workspace audit icon: " + e.getMessage());
//			return false;
//		}
//	}

//	/**
//	 * Observes the workspace audit tab
//	 * 
//	 * @return true if successful, false otherwise
//	 */
//	public boolean observeWorkspaceAuditTab() {
//		try {
//			page.waitForTimeout(1000);
//			logger.info("Observing workspace audit tab");
//			Locator auditTab = page.locator(Workspace_Audit_Locators.workspaceAuditTab);
//
//			if (auditTab.isVisible()) {
//				logger.info("Workspace audit tab is visible");
//				return true;
//			} else {
//				logger.error("Workspace audit tab not visible");
//				return false;
//			}
//		} catch (Exception e) {
//			logger.error("Failed to observe workspace audit tab: " + e.getMessage());
//			return false;
//		}
//	}

	/**
	 * Observes the workspace audit tab
	 * 
	 * @return true if successful, false otherwise
	 */
	public boolean observeWorkspaceAuditTab() {
		try {
			page.waitForTimeout(3000);
			if (page.getByText("Workspace Audit").isVisible()) {
				logger.info("Workspace audit tab is visible");
				return true;
			} else {
				logger.error("Workspace audit tab not visible");
				return false;
			}
		} catch (Exception e) {
			logger.error("Failed to observe workspace audit tab: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Observes workspace name in the workspace audit tab
	 * 
	 * @return true if successful, false otherwise
	 */
	public boolean observeWorkspaceNameInAuditTab() {
		try {
			page.waitForTimeout(3000);
			// Check if testContext is available
			if (testContext == null) {
				logger.error("TestContext is null. Cannot retrieve workspace name from shared data.");
				return false;
			}

			// Get workspace name from shared data
			Object workspaceNameObj = testContext.getSharedData("workspaceName");
			if (workspaceNameObj == null) {
				logger.error("Workspace name not found in shared data. Key: workspaceName");
				return false;
			}

			String workName = workspaceNameObj.toString();
			logger.info("Retrieved workspace name from shared data: " + workName);
			page.waitForTimeout(2000);
			if (page.getByTestId("table-data-testid-table-row-0").getByLabel(workName).isVisible()) {
				String name = page.getByTestId("table-data-testid-table-row-0").getByLabel(workName).textContent();
				logger.info("Workspace name found in audit tab: " + name);
				return true;
			} else {
				logger.error("Workspace name not visible in audit tab");
				return false;
			}
		} catch (Exception e) {
			logger.error("Failed to observe workspace name in audit tab: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Clicks on workspace name in the workspace audit tab using shared data
	 * 
	 * @return true if successful, false otherwise
	 */
	public boolean clickOnWorkspaceNameInAuditTab() {
		try {
			page.waitForTimeout(3000);
			// Check if testContext is available
			if (testContext == null) {
				logger.error("TestContext is null. Cannot retrieve workspace name from shared data.");
				return false;
			}

			// Get workspace name from shared data
			Object workspaceNameObj = testContext.getSharedData("workspaceName");
			if (workspaceNameObj == null) {
				logger.error("Workspace name not found in shared data. Key: workspaceName");
				return false;
			}

			String workName = workspaceNameObj.toString();
			logger.info("Retrieved workspace name from shared data: " + workName);

			if (page.getByTestId("table-data-testid-table-row-0").getByLabel(workName).isVisible()) {
				page.getByTestId("table-data-testid-table-row-0").getByLabel(workName).click();
				return true;
			} else {
				logger.error("Workspace name not visible in audit tab");
				return false;
			}
		} catch (Exception e) {
			logger.error("Failed to observe workspace name in audit tab: " + e.getMessage());
			return false;
		}
	}

//	/**
//	 * Observes workspace name in the workspace audit tab
//	 * 
//	 * @return true if successful, false otherwise
//	 */
//	public boolean observeWorkspaceNameInAuditTab() {
//		try {
//			// Check if testContext is available
//			if (testContext == null) {
//				logger.error("TestContext is null. Cannot retrieve workspace name from shared data.");
//				return false;
//			}
//
//			// Get workspace name from shared data
//			Object workspaceNameObj = testContext.getSharedData("workspaceName");
//			if (workspaceNameObj == null) {
//				logger.error("Workspace name not found in shared data. Key: workspaceName");
//				return false;
//			}
//
//			String workName = workspaceNameObj.toString();
//			logger.info("Retrieved workspace name from shared data: " + workName);
//
//			// Click on workspace name using specific locator
//			logger.info("Clicking on workspace name in audit tab: " + workName);
//			Locator workspaceName = page.locator("//span[@data-testid and @aria-label='" + workName + "']");
//
//			if (workspaceName.isVisible()) {
//				String name = workspaceName.textContent();
//				logger.info("Workspace name found in audit tab: " + name);
//				return true;
//			} else {
//				logger.error("Workspace name not visible in audit tab");
//				return false;
//			}
//		} catch (Exception e) {
//			logger.error("Failed to observe workspace name in audit tab: " + e.getMessage());
//			return false;
//		}
//	}

//	/**
//	 * Clicks on workspace name in the workspace audit tab using shared data
//	 * 
//	 * @return true if successful, false otherwise
//	 */
//	public boolean clickOnWorkspaceNameInAuditTab() {
//		try {
//			// Check if testContext is available
//			if (testContext == null) {
//				logger.error("TestContext is null. Cannot retrieve workspace name from shared data.");
//				return false;
//			}
//
//			// Get workspace name from shared data
//			Object workspaceNameObj = testContext.getSharedData("workspaceName");
//			if (workspaceNameObj == null) {
//				logger.error("Workspace name not found in shared data. Key: workspaceName");
//				return false;
//			}
//
//			String workName = workspaceNameObj.toString();
//			logger.info("Retrieved workspace name from shared data: " + workName);
//
//			// Click on workspace name using specific locator
//			logger.info("Clicking on workspace name in audit tab: " + workName);
//			Locator workspaceName = page.locator("//span[@data-testid and @aria-label='" + workName + "']");
//
//			if (workspaceName.isVisible()) {
//				workspaceName
//						.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//				workspaceName.click();
//				logger.info("Successfully clicked on workspace name in audit tab");
//				return true;
//			} else {
//				logger.error("Workspace name element not visible in audit tab");
//				return false;
//			}
//		} catch (Exception e) {
//			logger.error("Failed to click on workspace name in audit tab: " + e.getMessage());
//			return false;
//		}
//	}

	/**
	 * Clicks on workspace name in the workspace audit tab using provided workspace
	 * name
	 * 
	 * @param workspaceName the name of the workspace to click on
	 * @return true if successful, false otherwise
	 */
	public boolean clickOnWorkspaceNameInAuditTab(String workspaceName) {
		try {
			logger.info("Clicking on workspace name in audit tab: " + workspaceName);
			Locator workspaceNameLocator = page.locator("//span[@data-testid and @aria-label='" + workspaceName + "']");

			if (workspaceNameLocator.isVisible()) {
				workspaceNameLocator
						.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
				workspaceNameLocator.click();
				logger.info("Successfully clicked on workspace name in audit tab");
				return true;
			} else {
				logger.error("Workspace name element not visible in audit tab");
				return false;
			}
		} catch (Exception e) {
			logger.error("Failed to click on workspace name in audit tab: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Observes if side hug is opened
	 * 
	 * @return true if successful, false otherwise
	 */
	public boolean observeSideHugOpened() {
		try {
			logger.info("Observing if side hug is opened");
			Locator sideHug = page.locator(Workspace_Audit_Locators.sideHug);

			if (sideHug.isVisible()) {
				logger.info("Side hug is opened and visible");
				return true;
			} else {
				logger.error("Side hug not visible");
				return false;
			}
		} catch (Exception e) {
			logger.error("Failed to observe side hug: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Verifies the module name
	 * 
	 * @param expectedModuleName expected module name
	 * @return true if successful, false otherwise
	 */
	public boolean verifyModuleName(String expectedModuleName) {
		try {
			logger.info("Verifying module name: " + expectedModuleName);
			Locator moduleName = page.locator(Workspace_Audit_Locators.moduleName);

			if (moduleName.isVisible()) {
				String actualModuleName = moduleName.textContent();
				if (actualModuleName != null && actualModuleName.contains(expectedModuleName)) {
					logger.info("Module name verification successful. Expected: " + expectedModuleName + ", Actual: "
							+ actualModuleName);
					return true;
				} else {
					logger.error("Module name verification failed. Expected: " + expectedModuleName + ", Actual: "
							+ actualModuleName);
					return false;
				}
			} else {
				logger.error("Module name element not visible");
				return false;
			}
		} catch (Exception e) {
			logger.error("Failed to verify module name: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Verifies the training details
	 * 
	 * @param expectedTrainingDetails expected training details
	 * @return true if successful, false otherwise
	 */
	public boolean verifyTrainingDetails(String expectedTrainingDetails) {
		try {
			logger.info("Verifying training details: " + expectedTrainingDetails);
			Locator trainingDetails = page.locator(Workspace_Audit_Locators.trainingDetails);

			if (trainingDetails.isVisible()) {
				String actualTrainingDetails = trainingDetails.textContent();
				if (actualTrainingDetails != null && actualTrainingDetails.contains(expectedTrainingDetails)) {
					logger.info("Training details verification successful. Expected: " + expectedTrainingDetails
							+ ", Actual: " + actualTrainingDetails);
					return true;
				} else {
					logger.error("Training details verification failed. Expected: " + expectedTrainingDetails
							+ ", Actual: " + actualTrainingDetails);
					return false;
				}
			} else {
				logger.error("Training details element not visible");
				return false;
			}
		} catch (Exception e) {
			logger.error("Failed to verify training details: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Verifies the training status
	 * 
	 * @param expectedTrainingStatus expected training status
	 * @return true if successful, false otherwise
	 */
	public boolean verifyTrainingStatus(String expectedTrainingStatus) {
		try {
			logger.info("Verifying training status: " + expectedTrainingStatus);
			Locator trainingStatus = page.locator(Workspace_Audit_Locators.trainingStatus);

			if (trainingStatus.isVisible()) {
				String actualTrainingStatus = trainingStatus.textContent();
				if (actualTrainingStatus != null && actualTrainingStatus.contains(expectedTrainingStatus)) {
					logger.info("Training status verification successful. Expected: " + expectedTrainingStatus
							+ ", Actual: " + actualTrainingStatus);
					return true;
				} else {
					logger.error("Training status verification failed. Expected: " + expectedTrainingStatus
							+ ", Actual: " + actualTrainingStatus);
					return false;
				}
			} else {
				logger.error("Training status element not visible");
				return false;
			}
		} catch (Exception e) {
			logger.error("Failed to verify training status: " + e.getMessage());
			return false;
		}
	}

	/**
	 * // * Closes the workspace audit sidehug // * // * @return true if successful,
	 * false otherwise //
	 */
//	public boolean closeWorkspaceAuditSideHug() {
//		try {
//			logger.info("Closing workspace audit sidehug");
//			Locator closeButton = page.locator(Workspace_Audit_Locators.closeSideHugButton);
//
//			if (closeButton.isVisible()) {
//				closeButton
//						.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//				closeButton.click();
//				logger.info("Successfully closed workspace audit sidehug");
//				return true;
//			} else {
//				logger.error("Close button not visible in sidehug");
//				return false;
//			}
//		} catch (Exception e) {
//			logger.error("Failed to close workspace audit sidehug: " + e.getMessage());
//			return false;
//		}
//	}

	/*
	 * Closes the workspace audit sidehug
	 * 
	 * @return true if successful, false otherwise
	 */
	public boolean closeWorkspaceAuditSideHug() {
		try {
			if (page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Summary$")))
					.getByRole(AriaRole.IMG).isVisible()) {
				page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Summary$")))
						.getByRole(AriaRole.IMG).click();
				logger.info("Successfully closed workspace audit sidehug");
				return true;
			} else {
				logger.error("Close button not visible in sidehug");
				return false;
			}
		} catch (Exception e) {
			logger.error("Failed to close workspace audit sidehug: " + e.getMessage());
			return false;
		}
	}

}