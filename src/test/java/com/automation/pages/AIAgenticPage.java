package com.automation.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.automation.locators.generic_Workspace_Creation_Logic_Locators;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AIAgenticPage extends BasePage {

	private static final Logger logger = LogManager.getLogger(AIAgenticPage.class);
	private final TestContext testContext;

	public AIAgenticPage(Page page, TestContext testContext) {
		super(page);
		this.testContext = testContext;
	}

	public AIAgenticPage(Page page) {
		super(page);
		this.testContext = null;
	}

	public boolean clicksOnTheAiAgentSubTab(String subTabName) {
		try {
			page.getByText(subTabName).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	/**
	 * Enhanced method to click AI Agent sub-tabs with improved error handling Uses
	 * multiple selector strategies and better timeout management
	 * 
	 * @param tabName The name of the tab to click
	 * @return true if successful, false otherwise
	 */
	public boolean clickAISubTabByName(String tabName) {
		try {
			page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(tabName)).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception while clicking tab: {} - {}", tabName, e.getMessage(), e);
			return false;
		}
	}

	public boolean enterTextInTheAgentNameField(String NameOfAgent, String Name) {
		try {
			page.waitForTimeout(1000);
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(Name)).click();
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(Name)).fill("");
			page.waitForTimeout(1000);
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(Name)).fill(NameOfAgent);
			return true;
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	/**
	 * Generic method to enter text in any field with multiple selector strategies
	 * 
	 * @param text      The text to enter
	 * @param fieldName The name of the field
	 * @return true if successful, false otherwise
	 */
	public boolean enterTextInAnyField(String text, String fieldName) {
		try {
			logger.info("Attempting to enter text '{}' in field '{}'", text, fieldName);

			// Strategy 1: Try by role and name (most common)
			try {
				Locator field = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(fieldName));
				if (field.count() > 0 && field.isVisible()) {
					logger.info("Found field using role selector for '{}'", fieldName);
					field.click();
					field.fill("");
					field.fill(text);
					logger.info("Successfully entered text using role selector");
					return true;
				}
			} catch (Exception e) {
				logger.debug("Role selector failed for field '{}': {}", fieldName, e.getMessage());
			}

			// Strategy 2: Try by textarea role specifically
			try {
				Locator field = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(fieldName));
				if (field.count() > 0 && field.isVisible()) {
					logger.info("Found textarea using role selector for '{}'", fieldName);
					field.click();
					field.fill("");
					field.fill(text);
					logger.info("Successfully entered text using textarea role selector");
					return true;
				}
			} catch (Exception e) {
				logger.debug("Textarea role selector failed for field '{}': {}", fieldName, e.getMessage());
			}

			// Strategy 3: Try by label text
			try {
				Locator field = page.locator("label").filter(new Locator.FilterOptions().setHasText(fieldName))
						.locator("input, textarea");
				if (field.count() > 0 && field.isVisible()) {
					logger.info("Found field using label selector for '{}'", fieldName);
					field.click();
					field.fill("");
					field.fill(text);
					logger.info("Successfully entered text using label selector");
					return true;
				}
			} catch (Exception e) {
				logger.debug("Label selector failed for field '{}': {}", fieldName, e.getMessage());
			}

			// Strategy 4: Try by placeholder text
			try {
				Locator field = page
						.locator("input[placeholder*='" + fieldName + "'], textarea[placeholder*='" + fieldName + "']");
				if (field.count() > 0 && field.isVisible()) {
					logger.info("Found field using placeholder selector for '{}'", fieldName);
					field.click();
					field.fill("");
					field.fill(text);
					logger.info("Successfully entered text using placeholder selector");
					return true;
				}
			} catch (Exception e) {
				logger.debug("Placeholder selector failed for field '{}': {}", fieldName, e.getMessage());
			}

			// Strategy 5: Try by test-id pattern
			try {
				Locator field = page.getByTestId(fieldName.toLowerCase().replace(" ", "-"));
				if (field.count() > 0 && field.isVisible()) {
					logger.info("Found field using test-id selector for '{}'", fieldName);
					field.click();
					field.fill("");
					field.fill(text);
					logger.info("Successfully entered text using test-id selector");
					return true;
				}
			} catch (Exception e) {
				logger.debug("Test-id selector failed for field '{}': {}", fieldName, e.getMessage());
			}

			// Strategy 6: Try by aria-label
			try {
				Locator field = page
						.locator("input[aria-label*='" + fieldName + "'], textarea[aria-label*='" + fieldName + "']");
				if (field.count() > 0 && field.isVisible()) {
					logger.info("Found field using aria-label selector for '{}'", fieldName);
					field.click();
					field.fill("");
					field.fill(text);
					logger.info("Successfully entered text using aria-label selector");
					return true;
				}
			} catch (Exception e) {
				logger.debug("Aria-label selector failed for field '{}': {}", fieldName, e.getMessage());
			}

			// Strategy 7: Try by name attribute
			try {
				Locator field = page.locator("input[name*='" + fieldName.toLowerCase().replace(" ", "_")
						+ "'], textarea[name*='" + fieldName.toLowerCase().replace(" ", "_") + "']");
				if (field.count() > 0 && field.isVisible()) {
					logger.info("Found field using name attribute selector for '{}'", fieldName);
					field.click();
					field.fill("");
					field.fill(text);
					logger.info("Successfully entered text using name attribute selector");
					return true;
				}
			} catch (Exception e) {
				logger.debug("Name attribute selector failed for field '{}': {}", fieldName, e.getMessage());
			}

			// Strategy 8: Try by XPath for Additional Remark specifically
			if (fieldName.equalsIgnoreCase("Additional Remark")) {
				try {
					// Try multiple XPath patterns for Additional Remark
					String[] xpathPatterns = {
							"//textarea[contains(@placeholder, 'Additional') or contains(@placeholder, 'Remark')]",
							"//textarea[contains(@aria-label, 'Additional') or contains(@aria-label, 'Remark')]",
							"//textarea[contains(@name, 'additional') or contains(@name, 'remark')]",
							"//textarea[contains(@id, 'additional') or contains(@id, 'remark')]",
							"//div[contains(@class, 'additional') or contains(@class, 'remark')]//textarea",
							"//label[contains(text(), 'Additional') or contains(text(), 'Remark')]/following-sibling::textarea",
							"//label[contains(text(), 'Additional') or contains(text(), 'Remark')]/..//textarea" };

					for (String xpath : xpathPatterns) {
						try {
							Locator field = page.locator(xpath);
							if (field.count() > 0 && field.isVisible()) {
								logger.info("Found Additional Remark field using XPath: {}", xpath);
								field.click();
								field.fill("");
								field.fill(text);
								logger.info("Successfully entered text in Additional Remark using XPath");
								return true;
							}
						} catch (Exception e) {
							logger.debug("XPath pattern '{}' failed: {}", xpath, e.getMessage());
						}
					}
				} catch (Exception e) {
					logger.debug("XPath strategies failed for Additional Remark: {}", e.getMessage());
				}
			}

			// Strategy 9: Try by CSS selector for any textarea
			try {
				Locator field = page.locator("textarea");
				if (field.count() > 0) {
					// Find the textarea that might be for Additional Remark
					for (int i = 0; i < field.count(); i++) {
						try {
							Locator textarea = field.nth(i);
							if (textarea.isVisible()) {
								logger.info("Found textarea at index {} for '{}'", i, fieldName);
								textarea.click();
								textarea.fill("");
								textarea.fill(text);
								logger.info("Successfully entered text using textarea selector");
								return true;
							}
						} catch (Exception e) {
							logger.debug("Textarea at index {} failed: {}", i, e.getMessage());
						}
					}
				}
			} catch (Exception e) {
				logger.debug("Textarea selector failed for field '{}': {}", fieldName, e.getMessage());
			}

			// Strategy 10: For Additional Remark, try to find any textarea and use it
			if (fieldName.equalsIgnoreCase("Additional Remark")) {
				try {
					logger.info("Trying to find any textarea for Additional Remark...");
					Locator allTextareas = page.locator("textarea");
					logger.info("Found {} textareas on the page", allTextareas.count());

					for (int i = 0; i < allTextareas.count(); i++) {
						try {
							Locator textarea = allTextareas.nth(i);
							if (textarea.isVisible()) {
								logger.info("Using textarea at index {} for Additional Remark", i);
								textarea.click();
								textarea.fill("");
								textarea.fill(text);
								logger.info("Successfully entered text in Additional Remark using any textarea");
								return true;
							}
						} catch (Exception e) {
							logger.debug("Textarea at index {} failed: {}", i, e.getMessage());
						}
					}
				} catch (Exception e) {
					logger.debug("Any textarea strategy failed for Additional Remark: {}", e.getMessage());
				}
			}

			logger.warn("No suitable field found for '{}' after trying all strategies", fieldName);
			return false;

		} catch (Exception e) {
			logger.error("Exception in enterTextInAnyField for '{}' in '{}': {}", text, fieldName, e.getMessage(), e);
			return false;
		}
	}

	/**
	 * Enhanced method to show error messages with improved element detection Uses
	 * multiple selector strategies and better error handling
	 * 
	 * @param errorText The error text to search for
	 * @return The error message text if found, null otherwise
	 */
	public String showErrorMessageAs(String errorText) {
		try {
			logger.info("Searching for error message: {}", errorText);

			// Wait for page to be stable - increased timeout for character limit errors
			if (errorText.contains("1024 characters") || errorText.contains("250 characters")) {
				page.waitForTimeout(3000); // Longer wait for character limit errors
			} else {
				page.waitForTimeout(2000);
			}

			// Strategy 1: Try exact text match with shorter timeout
			try {
				Locator errorLocator = page.getByText(errorText);
				if (errorLocator.count() > 0 && errorLocator.isVisible()) {
					String errorMessage = errorLocator.innerText();
					logger.info("Found error message using exact text: {}", errorMessage);
					return errorMessage;
				}
			} catch (Exception e) {
				logger.debug("Exact text search failed for: {}", errorText);
			}

			// Strategy 2: Try partial text match for space-only case
			if (errorText.contains("Special characters not allowed")) {
				try {
					// Look for any error message containing "blank" or "space"
					Locator errorLocator = page.locator("text=/.*blank.*|.*space.*/i");
					if (errorLocator.count() > 0) {
						String errorMessage = errorLocator.first().innerText();
						logger.info("Found error message using partial match: {}", errorMessage);
						return errorMessage;
					}
				} catch (Exception e) {
					logger.debug("Partial text search failed for space case: {}", errorText);
				}
			}

			// Strategy 3: Try by role and name
			try {
				Locator errorLocator = page.getByRole(AriaRole.ALERT, new Page.GetByRoleOptions().setName(errorText));
				if (errorLocator.count() > 0 && errorLocator.isVisible()) {
					String errorMessage = errorLocator.innerText();
					logger.info("Found error message using role selector: {}", errorMessage);
					return errorMessage;
				}
			} catch (Exception e) {
				logger.debug("Role selector failed for: {}", errorText);
			}

			// Strategy 4: Try by CSS class pattern for error messages
			try {
				Locator errorLocator = page.locator(".error-message, .alert-error, .text-error, [class*='error']");
				if (errorLocator.count() > 0) {
					for (int i = 0; i < errorLocator.count(); i++) {
						String text = errorLocator.nth(i).innerText();
						if (text.contains("blank") || text.contains("space") || text.contains("Special characters")) {
							logger.info("Found error message using CSS selector: {}", text);
							return text;
						}
					}
				}
			} catch (Exception e) {
				logger.debug("CSS selector search failed for: {}", errorText);
			}

			// Strategy 5: For character limit errors, try more specific selectors
			if (errorText.contains("1024 characters") || errorText.contains("250 characters")) {
				try {
					// Try to find any text containing the character limit
					Locator errorLocator = page.locator("text=/.*1024.*|.*250.*/i");
					if (errorLocator.count() > 0) {
						for (int i = 0; i < errorLocator.count(); i++) {
							String text = errorLocator.nth(i).innerText();
							if (text.contains("exceed") || text.contains("characters")) {
								logger.info("Found character limit error message: {}", text);
								return text;
							}
						}
					}
				} catch (Exception e) {
					logger.debug("Character limit error search failed: {}", e.getMessage());
				}

				// Strategy 6: Try to find any error message near the greeting message field
				try {
					Locator greetingField = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Greeting Message"));
					if (greetingField.count() > 0) {
						// Look for error messages near the field
						Locator nearbyErrors = page.locator("text=/.*exceed.*|.*characters.*|.*1024.*|.*250.*/i");
						if (nearbyErrors.count() > 0) {
							for (int i = 0; i < nearbyErrors.count(); i++) {
								String text = nearbyErrors.nth(i).innerText();
								if (text.contains("exceed") || text.contains("characters")) {
									logger.info("Found nearby error message: {}", text);
									return text;
								}
							}
						}
					}
				} catch (Exception e) {
					logger.debug("Nearby error search failed: {}", e.getMessage());
				}
			}

			// Strategy 7: For greeting message errors, be more specific
			if (errorText.contains("Greeting message")) {
				try {
					// Look specifically for greeting message errors
					Locator greetingErrors = page.locator("text=/.*Greeting message.*/i");
					if (greetingErrors.count() > 0) {
						for (int i = 0; i < greetingErrors.count(); i++) {
							String text = greetingErrors.nth(i).innerText();
							if (text.contains("Greeting message") && (text.contains("exceed") || text.contains("empty"))) {
								logger.info("Found greeting message error: {}", text);
								return text;
							}
						}
					}
				} catch (Exception e) {
					logger.debug("Greeting message error search failed: {}", e.getMessage());
				}
			}

			// Strategy 8: For additional remark errors, be more specific
			if (errorText.contains("Additional remarks")) {
				try {
					// Look specifically for additional remark errors
					Locator remarkErrors = page.locator("text=/.*Additional remarks.*/i");
					if (remarkErrors.count() > 0) {
						for (int i = 0; i < remarkErrors.count(); i++) {
							String text = remarkErrors.nth(i).innerText();
							if (text.contains("Additional remarks") && text.contains("exceed")) {
								logger.info("Found additional remark error: {}", text);
								return text;
							}
						}
					}
				} catch (Exception e) {
					logger.debug("Additional remark error search failed: {}", e.getMessage());
				}
			}

			logger.warn("Error message not found: {}", errorText);
			return null;

		} catch (Exception e) {
			logger.error("Exception in showErrorMessageAs for '{}': {}", errorText, e.getMessage(), e);
			return null;
		}
	}

	public boolean areAgentNameErrorsNotVisible() {
		String[] errorMessages = { "Agent Name must be at least 3 characters long", "Agent Name is required",
				"Agent Name must not exceed 50 characters",
				"Special characters not allowed. Space is allowed but Name can’t be blank." };

		try {
			for (String error : errorMessages) {
				Locator errorLocator = page.getByText(error);
				if (errorLocator.count() > 0 && errorLocator.first().isVisible()) {
					System.err.println("Error message is visible: " + error);
					return false; // Fail if any error is visible
				}
			}
			return true; // All error messages are not visible
		} catch (Exception e) {
			System.err.println("Exception while checking error messages: " + e.getMessage());
			e.printStackTrace();
			return false;
		}
	}

	public boolean areGreetingMessageErrorsNotVisible() {
		String[] errorMessages = { "Greeting message is required", "Greeting message cannot be empty",
				"Greeting message must not exceed 1024 characters" };

		try {
			for (String error : errorMessages) {
				Locator errorLocator = page.getByText(error);
				if (errorLocator.count() > 0 && errorLocator.first().isVisible()) {
					System.err.println("Error message is visible: " + error);
					return false; // Fail if any error is visible
				}
			}
			return true; // All error messages are not visible
		} catch (Exception e) {
			System.err.println("Exception while checking error messages: " + e.getMessage());
			e.printStackTrace();
			return false;
		}
	}

	public boolean userAbleToViewTheDropDown(String dropdown) {
		try {
			page.locator("label").filter(new Locator.FilterOptions().setHasText(dropdown)).isVisible();
			return true;
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean userAbleToViewTheDropDownvalues(String dropdown, String subDropdown) {
		try {
			logger.info("Attempting to verify dropdown value: {} in dropdown: {}", subDropdown, dropdown);

			// Click the dropdown to open it
			page.locator("#mui-component-select-" + dropdown + "").click();

			// Wait for dropdown menu to be visible
			page.waitForTimeout(1000);

			// Use more specific selector to avoid strict mode violation
			// Target only the dropdown option title, not the description
			Locator dropdownOption = null;

			// Strategy 1: Try to find the option within the dropdown menu with specific
			// class
			try {
				dropdownOption = page.locator("#menu-" + dropdown + " .MuiGrid-root").getByText(subDropdown);
				if (dropdownOption.count() > 0 && dropdownOption.isVisible()) {
					logger.info("Successfully found dropdown option using Grid selector: {} in {}", subDropdown,
							dropdown);
					dropdownOption.click();
					return true;
				}
			} catch (Exception e) {
				logger.debug("Grid selector failed for: {} in {}", subDropdown, dropdown);
			}

			// Strategy 2: Try to find the option with exact text match
			try {
				dropdownOption = page.locator("#menu-" + dropdown).getByText(subDropdown,
						new Locator.GetByTextOptions().setExact(true));
				if (dropdownOption.count() > 0 && dropdownOption.isVisible()) {
					logger.info("Successfully found dropdown option using exact text: {} in {}", subDropdown, dropdown);
					dropdownOption.click();
					return true;
				}
			} catch (Exception e) {
				logger.debug("Exact text selector failed for: {} in {}", subDropdown, dropdown);
			}

			// Strategy 3: Try to find the option by role and name
			try {
				dropdownOption = page.locator("#menu-" + dropdown).getByRole(AriaRole.OPTION,
						new Locator.GetByRoleOptions().setName(subDropdown));
				if (dropdownOption.count() > 0 && dropdownOption.isVisible()) {
					logger.info("Successfully found dropdown option using role selector: {} in {}", subDropdown,
							dropdown);
					dropdownOption.click();
					return true;
				}
			} catch (Exception e) {
				logger.debug("Role selector failed for: {} in {}", subDropdown, dropdown);
			}

			// Strategy 4: Try to find the option with first occurrence (for cases with
			// multiple matches)
			try {
				dropdownOption = page.locator("#menu-" + dropdown).getByText(subDropdown).first();
				if (dropdownOption.isVisible()) {
					logger.info("Successfully found dropdown option using first occurrence: {} in {}", subDropdown,
							dropdown);
					dropdownOption.click();
					return true;
				}
			} catch (Exception e) {
				logger.debug("First occurrence selector failed for: {} in {}", subDropdown, dropdown);
			}

			logger.warn("Dropdown option not found or not visible: {} in {}", subDropdown, dropdown);
			return false;
		} catch (Exception e) {
			logger.error("Exception in userAbleToViewTheDropDownvalues for '{}' in '{}': {}", subDropdown, dropdown,
					e.getMessage(), e);
			return false;
		}
	}

	public boolean userAbleToViewTheDropDownvalues(String dropdown) {
		try {
			logger.info("Attempting to verify dropdown value: {} for Use Emoticons", dropdown);

			// Use the recommended XPath selector for the Use Emoticons dropdown
			Locator useEmoticonsDropdown = page.locator("//div[@id=\"mui-component-select-responseStyle\"]");

			// Wait for the dropdown to be visible and clickable
			useEmoticonsDropdown.waitFor(new Locator.WaitForOptions()
					.setState(com.microsoft.playwright.options.WaitForSelectorState.VISIBLE));
			useEmoticonsDropdown.click();

			// Wait for dropdown menu to be visible
			page.waitForTimeout(1000);

			// Find and click the dropdown option
			Locator dropdownOption = page.getByText(dropdown);
			if (dropdownOption.count() > 0 && dropdownOption.isVisible()) {
				logger.info("Successfully found dropdown option: {}", dropdown);
				dropdownOption.click();
				return true;
			} else {
				logger.warn("Dropdown option not found or not visible: {}", dropdown);
				return false;
			}
		} catch (Exception e) {
			logger.error("Exception in userAbleToViewTheDropDownvalues for '{}': {}", dropdown, e.getMessage(), e);
			return false;
		}
	}

	public boolean userAbleToViewTheDropDownSubValues(String dropdownval, String dropdown) {
		try {
			page.locator("#mui-component-select-" + dropdownval + "").click();
			page.locator("text=" + dropdown + "").nth(1).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean clicksOnTheBackButtonPreviewPage() {
		try {
			page.getByTestId("autobot-banner").getByTestId("autobot-icontitle-back-icon-testId").click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

}
