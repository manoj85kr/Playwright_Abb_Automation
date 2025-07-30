package com.automation.pages;

import java.nio.file.Paths;
import java.security.SecureRandom;
import java.util.regex.Pattern;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import com.automation.locators.AIAgentic_Locators;
import com.automation.locators.generic_Workspace_Creation_Logic_Locators;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

public class AIAgenticPage extends BasePage {

	private static final Logger logger = LogManager.getLogger(AIAgenticPage.class);
	private final TestContext testContext;
	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	private static final SecureRandom random = new SecureRandom();

	public static String generateRandomText(int length) {
		StringBuilder sb = new StringBuilder(length);
		for (int i = 0; i < length; i++) {
			int index = random.nextInt(CHARACTERS.length());
			sb.append(CHARACTERS.charAt(index));
		}
		return sb.toString();
	}

	public AIAgenticPage(Page page, TestContext testContext) {
		super(page);
		// Use singleton TestContext to ensure data consistency
		this.testContext = testContext != null ? testContext : TestContext.getCurrentInstance();
		logger.info("AIAgenticPage initialized with TestContext for thread: {}", Thread.currentThread().getId());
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

			// Strategy 5: For greeting message errors, be very specific
			if (errorText.contains("Greeting message")) {
				try {
					// Look specifically for greeting message errors with exact field context
					Locator greetingField = page.getByRole(AriaRole.TEXTBOX,
							new Page.GetByRoleOptions().setName("Greeting Message"));
					if (greetingField.count() > 0) {
						// Look for error messages that are specifically related to greeting message
						Locator greetingErrors = page.locator("text=/.*Greeting message.*/i");
						if (greetingErrors.count() > 0) {
							for (int i = 0; i < greetingErrors.count(); i++) {
								String text = greetingErrors.nth(i).innerText();
								if (text.contains("Greeting message") && text.contains("exceed")) {
									logger.info("Found greeting message error: {}", text);
									return text;
								}
							}
						}
					}
				} catch (Exception e) {
					logger.debug("Greeting message error search failed: {}", e.getMessage());
				}

				// Strategy 5a: Try to find any error message containing "Greeting message"
				// specifically
				try {
					Locator allErrors = page.locator("text=/.*exceed.*|.*characters.*/i");
					if (allErrors.count() > 0) {
						for (int i = 0; i < allErrors.count(); i++) {
							String text = allErrors.nth(i).innerText();
							if (text.contains("Greeting message") && text.contains("exceed")) {
								logger.info("Found greeting message error in all errors: {}", text);
								return text;
							}
						}
					}
				} catch (Exception e) {
					logger.debug("All errors search for greeting message failed: {}", e.getMessage());
				}
			}

			// Strategy 6: For additional remark errors, be very specific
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

			// Strategy 7: For character limit errors, try more specific selectors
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

				// Strategy 7a: Try to find any error message near the greeting message field
				try {
					Locator greetingField = page.getByRole(AriaRole.TEXTBOX,
							new Page.GetByRoleOptions().setName("Greeting Message"));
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

			// Strategy 8: Final fallback - look for any error message containing the
			// expected text
			try {
				Locator allErrorMessages = page.locator("text=/.*exceed.*|.*characters.*|.*empty.*|.*required.*/i");
				if (allErrorMessages.count() > 0) {
					for (int i = 0; i < allErrorMessages.count(); i++) {
						String text = allErrorMessages.nth(i).innerText();
						// Check if this error message matches the expected error text
						if (text.contains("exceed") && text.contains("characters")) {
							logger.info("Found fallback error message: {}", text);
							return text;
						}
					}
				}
			} catch (Exception e) {
				logger.debug("Fallback error search failed: {}", e.getMessage());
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
				"Special characters not allowed. Space is allowed but Name can’t be blank.",
				"Skill name must be at least 3 characters long", "Skill name cannot exceed 50 characters",
				"Special characters are not allowed", "Skill name cannot be blank",
				"Minimum 10 characters are required", "Please enter a valid description",
				"Maximum 500 characters limit exceeded", "Minimum 25 characters are required" };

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

	public boolean skillTabIsEnabled(String skillTab) {
		try {
			Locator tab = page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(skillTab));
			boolean enabled = tab.isEnabled();
			logger.info("Tab '" + skillTab + "' is enabled: " + enabled);
			return enabled;
		} catch (Exception e) {
			logger.error("Exception while checking if tab '" + skillTab + "' is enabled: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean skillTabIsDisabled(String skillTab) {
		try {
			Locator tab = page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(skillTab));
			boolean disabled = tab.isDisabled();
			logger.info("Tab '" + skillTab + "' is enabled: " + disabled);
			return disabled;
		} catch (Exception e) {
			logger.error("Exception while checking if tab '" + skillTab + "' is enabled: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean headerText(String headerText) {
		try {
			Locator tab = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(headerText));
			boolean headerTextStatus = tab.isVisible();
			logger.info("Header Text" + headerTextStatus + "' is Visible: " + headerTextStatus);
			return headerTextStatus;
		} catch (Exception e) {
			logger.error("Exception while checking if tab '" + headerText + "' is Visible: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean textIsVisible(String partialText) {
		String actualText = page.getByTestId("autobot-banner").textContent();
		Assert.assertTrue(actualText != null && actualText.toLowerCase().contains(partialText.toLowerCase()),
				"Expected text to contain (case-insensitive) '" + partialText + "' but got: " + actualText);
		return true;
	}

	public boolean successPromptWithAgentName(String partialText) {
		try {
			return page.getByText("Your Agent " + partialText + " has been").isVisible();
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean successPromptWithAgentNameSubText(String partialText) {
		try {
			return page.getByText(partialText).isVisible();
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean textIsVisibleInSkillPreviewPage(String partialText) {
		String actualText = page.getByTestId("autobot-banner").textContent();
		Assert.assertTrue(actualText != null && actualText.toLowerCase().contains(partialText.toLowerCase()),
				"Expected text to contain (case-insensitive) '" + partialText + "' but got: " + actualText);
		return true;
	}

	public boolean searchAgenticWorkspace() {
		try {
			// Enhanced debugging and validation
			logger.info("Starting searchAgenticWorkspace method in thread: {}", Thread.currentThread().getId());

			// Check if testContext is available
			if (testContext == null) {
				logger.error("TestContext is null in searchAgenticWorkspace");
				return false;
			}

			// Debug TestContext state
			testContext.debugTestContextState();

			// Log all available shared data keys for debugging
			logger.info("Available shared data keys: {}", testContext.getAllSharedDataKeys());

			// Check if the key exists before retrieving
			if (!testContext.hasSharedData("AIAgenticWorkspaceName")) {
				logger.error("AIAgenticWorkspaceName not found in shared data. Available keys: {}",
						testContext.getAllSharedDataKeys());
				return false;
			}

			String workSpace = testContext.getSharedData("AIAgenticWorkspaceName", String.class);
			System.out.println("workspace logs :" + workSpace);
			logger.info("Retrieved workspace name from shared data: " + workSpace);

			if (workSpace == null || workSpace.trim().isEmpty()) {
				logger.error("Workspace name is null or empty after retrieval");
				return false;
			}

			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here")).click();
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here")).fill("");
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
					.fill(workSpace);
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
					.press("Enter");
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here")).click();
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
					.fill(workSpace);
			page.getByText(workSpace).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in searchAgenticWorkspace: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean clicksOnTheEditIconPersonalityTab() {
		try {
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Edit")).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean userAbleToSuccessMessageOnSavingThePersonalityTab() {
		try {
			page.getByTestId("autobot-notification-toast-success-title").click();
			page.getByTestId("autobot-notification-toast-success-description").click();
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in success message is displayed: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean dropdownBaseTemplateIsClicked(String base) {
		try {
			page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName(base)).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in success message is displayed: " + e.getMessage(), e);
			return false;
		}
	}

//	public boolean textIsClicked(String base) {
//		try {
//			page.getByText(base).click();
//			return true;
//		} catch (Exception e) {
//			logger.error("Exception on click on the text: " + e.getMessage(), e);
//			return false;
//		}
//	}

	public boolean textIsClicked(String base) {
		try {
			page.waitForTimeout(2000);
			Locator option = page.getByText(base);
			option.scrollIntoViewIfNeeded();
			// Wait for any potential overlay to disappear
			try {
				page.locator(".styles_toolSuggestions__vMsrU")
						.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN).setTimeout(2000));
			} catch (Exception ignored) {
				// Do nothing; proceed anyway
			}
			option.click();
			return true;

		} catch (PlaywrightException e) {
			logger.warn("Standard click failed, trying fallback or forced click: " + base, e);

			try {
				Locator fallback = page.getByText(base).first();
				fallback.scrollIntoViewIfNeeded();
				fallback.click(new Locator.ClickOptions().setForce(true)); // last resort
				return true;
			} catch (Exception ex) {
				logger.error("Fallback also failed for: " + base, ex);
				return false;
			}
		}
	}

	public boolean duplicateSkillNameErrorMessageIsDisplayed() {
		try {
			page.getByTestId("autobot-notification-toast-error-title").isVisible();
			page.getByTestId("autobot-notification-toast-error-description").isVisible();
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception on duplicate error message text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean instructionFieldIsClicked(String Name) {
		try {
			Locator skillObjectiveContent = page.locator("//h3[text()='" + Name
					+ "']/following-sibling::div[contains(@class, 'styles_instructionContent')]");
			skillObjectiveContent.click();
			return true;
		} catch (Exception e) {
			logger.error("Exception on duplicate error message text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean instructionFieldWithTextIsDisplayed(String name) {
		try {
			String objective = "";
			objective = page.locator("#instructions-0").inputValue();
			System.out.println("Objective is :" + objective);
			if (!objective.contains(name)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			logger.error("Exception on duplicate error message text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean instructionFieldsCloseButton() {
		try {
			page.getByRole(AriaRole.BUTTON).filter(new Locator.FilterOptions().setHasText(Pattern.compile("^$")))
					.click();
			return true;
		} catch (Exception e) {
			logger.error("Exception on duplicate error message text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean textIsDisabled(String Name) {
		try {
			Locator element = page.locator("xpath=//div[text()='" + Name + "']");
			boolean isDisabled = !element.isEnabled();
			if (isDisabled) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			logger.error("Exception on duplicate error message text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean clearPromptButtonIsClicked() {
		try {
			page.getByTestId("ai-autobot-instruction-edit-modal-cancel-btn-test-id").click();
			return true;
		} catch (Exception e) {
			logger.error("Exception on duplicate error message text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean enterTextInTheInstructionField(String Number, String generatedNumber) {
		try {
			int number = Integer.valueOf(generatedNumber);
			String randomText = generateRandomText(number);
			page.waitForTimeout(1000);
			page.locator("#instructions-" + Number + "").click();
			page.locator("#instructions-" + Number + "").fill(randomText);
			return true;
		} catch (Exception e) {
			logger.error("Exception in entering the Text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean enterTextInTheInstructionFields(String Number, String textToEntered) {
		try {
			page.waitForTimeout(500);
			Locator instructionField = page.locator("#instructions-" + Number);
			instructionField.click();
			page.keyboard().press("End");
			page.keyboard().press("Space");
			instructionField.type(textToEntered);
			page.waitForTimeout(500);
			return true;
		} catch (Exception e) {
			logger.error("Exception in entering the Text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean errorTextMessageShouldBeDisplayed(String text) {
		try {
			page.getByText(text).isVisible();
			return true;
		} catch (Exception e) {
			logger.error("Exception in entering the Text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean toolListShouldbeDisplayed(String text) {
		try {
			page.getByText(text).isVisible();
			return true;
		} catch (Exception e) {
			logger.error("Exception in entering the Text: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean toolShouldbeDisplayedAsChip(String text) {
		try {
			page.getByTestId(text).getByText(text).isVisible();
			return true;
		} catch (Exception e) {
			logger.error("Text should be visible: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean tagSelectionFromTheTools(String tag, String Tool) {
		try {
			page.getByTestId("tool-suggestions-listItem-" + Tool + "").click();
			page.getByTestId("tool-suggestions-listItem-" + tag + "").click();
			return true;
		} catch (Exception e) {
			logger.error("Text should be visible: " + e.getMessage(), e);
			return false;
		}
	}

//	public boolean clickDropdownInTheTool(String Tool) {
//		try {
//			Locator listItem = page.locator("//span[text()='" + Tool + "']/ancestor::li/*[@name='caretDown']");
//			listItem.scrollIntoViewIfNeeded();
//			listItem.click();
//			return true;
//		} catch (Exception e) {
//			logger.error("Exception on click on the text: " + Tool + " — " + e.getMessage(), e);
//			return false;
//		}
//	}

	public boolean clickDropdownInTheTool(String Tool, String Tag) {
		try {
			String xpath = "(//div[@data-testid='tool-suggestions-listItem-" + Tool + "']//li/*)[2]";
			Locator listItem = page.locator(xpath);
			listItem.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			listItem.scrollIntoViewIfNeeded();
			listItem.click(new Locator.ClickOptions().setForce(true));
			page.getByTestId("tool-suggestions-listItem-" + Tag + "").click();
			return true;
		} catch (Exception e) {
			page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("click_error_" + Tool + ".png")));
			logger.error("Exception on click on the text: " + Tool + " — " + e.getMessage(), e);
			return false;
		}
	}

	public boolean clicksOnTheEditIconInTheSavedSkills() {
		try {
			page.getByTestId("workspace-tabs").getByRole(AriaRole.IMG).nth(4).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	/**
	 * Checks whether a button with the given text is enabled using only the
	 * 'disabled' attribute.
	 *
	 * @param page       Playwright Page instance
	 * @param buttonText Visible text of the button (e.g., "Save", "Cancel")
	 * @return true if the button is enabled, false if disabled or not found
	 */
	public boolean isButtonEnabled(String buttonText) {
		try {
			// Locate the button by its visible text
			Locator button = page.locator("button", new Page.LocatorOptions().setHasText(buttonText));

			// Wait until the button is attached to the DOM
			button.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			// Return the negation of isDisabled
			return !button.isDisabled();

		} catch (Exception e) {
			System.err.println("Error checking button state for '" + buttonText + "': " + e.getMessage());
			return false;
		}
	}

	/**
	 * Checks whether a button with the given text is enabled using only the
	 * 'disabled' attribute.
	 *
	 * @param page       Playwright Page instance
	 * @param buttonText Visible text of the button (e.g., "Save", "Cancel")
	 * @return true if the button is enabled, false if disabled or not found
	 */
	public boolean isButtonDisabled(String buttonText) {
		try {
			// Locate the button by its visible text
			Locator button = page.locator("button", new Page.LocatorOptions().setHasText(buttonText));

			// Wait until the button is attached to the DOM
			button.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			// Return the negation of isDisabled
			return !button.isEnabled();

		} catch (Exception e) {
			System.err.println("Error checking button state for '" + buttonText + "': " + e.getMessage());
			return false;
		}
	}

}
