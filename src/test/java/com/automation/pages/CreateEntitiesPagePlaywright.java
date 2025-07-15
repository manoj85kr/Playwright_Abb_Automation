package com.automation.pages;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.automation.config.PlaywrightFactory;
import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.microsoft.playwright.Page;

public class CreateEntitiesPagePlaywright extends BasePage {

	private static final Logger logger = LogManager.getLogger(CreateEntitiesPagePlaywright.class);
	protected PropertyManager prop = PropertyManager.getInstance();
	private Page page;

	public CreateEntitiesPagePlaywright(Page page) {
		super(page);
		this.page = page;
	}

	/**
	 * Navigate to the Entities tab
	 */
	public void navigateToEntitiesTab() {
		try {
			logger.info("Navigating to Entities tab");
			String entitiesTabLocator = tabSelection("Entities");
			page.waitForSelector(entitiesTabLocator, new Page.WaitForSelectorOptions().setTimeout(10000));
			page.click(entitiesTabLocator);
			logger.info("Successfully navigated to Entities tab");
		} catch (Exception e) {
			logger.error("Failed to navigate to Entities tab: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Click on Create Entity button
	 */
	public void clickCreateEntityButton() {
		try {
			logger.info("Clicking Create Entity button");
			page.waitForSelector(Create_Entities_Locators.createEntityButton,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.click(Create_Entities_Locators.createEntityButton);
			logger.info("Successfully clicked Create Entity button");
		} catch (Exception e) {
			logger.error("Failed to click Create Entity button: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Enter entity name
	 */
	public void enterEntityName(String entityName) {
		try {
			logger.info("Entering entity name: " + entityName);
			page.waitForSelector(Create_Entities_Locators.workspaceEntitiesName,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.fill(Create_Entities_Locators.workspaceEntitiesName, entityName);
			logger.info("Successfully entered entity name");
		} catch (Exception e) {
			logger.error("Failed to enter entity name: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Enter entity description
	 */
	public void enterEntityDescription(String description) {
		try {
			logger.info("Entering entity description: " + description);
			page.waitForSelector(Create_Entities_Locators.workspaceEntitiesDescription,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.fill(Create_Entities_Locators.workspaceEntitiesDescription, description);
			logger.info("Successfully entered entity description");
		} catch (Exception e) {
			logger.error("Failed to enter entity description: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Select entity type from dropdown
	 */
	public void selectEntityType(String entityType) {
		try {
			logger.info("Selecting entity type: " + entityType);
			page.waitForSelector(Create_Entities_Locators.workspaceEntitiesTypeDropDown,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.click(Create_Entities_Locators.workspaceEntitiesTypeDropDown);

			// Wait for dropdown options to appear
			page.waitForSelector("//li[contains(text(),'" + entityType + "')]",
					new Page.WaitForSelectorOptions().setTimeout(5000));
			page.click("//li[contains(text(),'" + entityType + "')]");
			logger.info("Successfully selected entity type: " + entityType);
		} catch (Exception e) {
			logger.error("Failed to select entity type: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Select mapped intent from dropdown
	 */
	public void selectMappedIntent(String intentName) {
		try {
			logger.info("Selecting mapped intent: " + intentName);
			page.waitForSelector(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.click(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated);

			// Wait for dropdown options to appear
			page.waitForSelector("//li[contains(text(),'" + intentName + "')]",
					new Page.WaitForSelectorOptions().setTimeout(5000));
			page.click("//li[contains(text(),'" + intentName + "')]");
			logger.info("Successfully selected mapped intent: " + intentName);
		} catch (Exception e) {
			logger.error("Failed to select mapped intent: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Expand additional parameters section
	 */
	public void expandAdditionalParameters() {
		try {
			logger.info("Expanding additional parameters section");
			page.waitForSelector(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown,
					new Page.WaitForSelectorOptions().setTimeout(10000));

			// Check if already expanded
			String ariaExpanded = page.getAttribute(
					Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown, "aria-expanded");
			if (!"true".equalsIgnoreCase(ariaExpanded)) {
				page.click(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);
			}
			logger.info("Successfully expanded additional parameters section");
		} catch (Exception e) {
			logger.error("Failed to expand additional parameters section: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Add sample values to additional parameters
	 */
	public void addSampleValues(String sampleValue) {
		try {
			logger.info("Adding sample value: " + sampleValue);
			page.waitForSelector(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.fill(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues, sampleValue);
			page.press(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues, "Enter");
			logger.info("Successfully added sample value");
		} catch (Exception e) {
			logger.error("Failed to add sample value: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Enter root value for entity
	 */
	public void enterRootValue(String rootValue) {
		try {
			logger.info("Entering root value: " + rootValue);
			page.waitForSelector(Create_Entities_Locators.entityRootValueInput,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.fill(Create_Entities_Locators.entityRootValueInput, rootValue);
			logger.info("Successfully entered root value");
		} catch (Exception e) {
			logger.error("Failed to enter root value: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Enter accepted values for entity
	 */
	public void enterAcceptedValues(String acceptedValues) {
		try {
			logger.info("Entering accepted values: " + acceptedValues);
			String[] values = acceptedValues.split(";");
			for (String value : values) {
				String trimmedValue = value.trim();
				page.waitForSelector(Create_Entities_Locators.entityAcceptedValueInput,
						new Page.WaitForSelectorOptions().setTimeout(10000));
				page.click(Create_Entities_Locators.entityAcceptedValueInput);
				page.fill(Create_Entities_Locators.entityAcceptedValueInput, trimmedValue);
				// Simulate pressing Enter to add the value
				page.keyboard().press("Enter");
				logger.info("Successfully entered accepted value: " + trimmedValue);
			}
		} catch (Exception e) {
			logger.error("Failed to enter accepted values: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Enter regex pattern for entity
	 */
	public void enterRegexPattern(String regexPattern) {
		try {
			logger.info("Entering regex pattern: " + regexPattern);
			page.waitForSelector(Create_Entities_Locators.entityRegexLabelInput,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.fill(Create_Entities_Locators.entityRegexLabelInput, regexPattern);
			logger.info("Successfully entered regex pattern");
		} catch (Exception e) {
			logger.error("Failed to enter regex pattern: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Save entity
	 */
	public void saveEntity() {
		try {
			logger.info("Saving entity");
			page.waitForSelector(Create_Entities_Locators.saveEntityButton,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.click(Create_Entities_Locators.saveEntityButton);
			logger.info("Successfully saved entity");
		} catch (Exception e) {
			logger.error("Failed to save entity: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Create a complete entity with all required fields
	 */
	public boolean createEntity(String entityName, String entityDescription, String entityType, String mappedIntent,
			String rootValue, String acceptedValues) {
		try {
			logger.info("Creating entity: " + entityName);

			// Navigate to entities tab
			navigateToEntitiesTab();

			// Click create entity button
			clickCreateEntityButton();

			// Fill entity details
			enterEntityName(entityName);
			enterEntityDescription(entityDescription);
			selectEntityType(entityType);
			selectMappedIntent(mappedIntent);

			// Fill additional fields based on entity type
			if (rootValue != null && !rootValue.isEmpty()) {
				enterRootValue(rootValue);
			}

			if (acceptedValues != null && !acceptedValues.isEmpty()) {
				enterAcceptedValues(acceptedValues);
			}

			// Save entity
			saveEntity();

			logger.info("Successfully created entity: " + entityName);
			return true;

		} catch (Exception e) {
			logger.error("Failed to create entity: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Create entity with additional parameters
	 */
	public boolean createEntityWithAdditionalParameters(String entityName, String entityDescription, String entityType,
			String mappedIntent, List<String> sampleValues) {
		try {
			logger.info("Creating entity with additional parameters: " + entityName);

			// Navigate to entities tab
			navigateToEntitiesTab();

			// Click create entity button
			clickCreateEntityButton();

			// Fill entity details
			enterEntityName(entityName);
			enterEntityDescription(entityDescription);
			selectEntityType(entityType);
			selectMappedIntent(mappedIntent);

			// Add additional parameters
			expandAdditionalParameters();

			// Add sample values
			if (sampleValues != null && !sampleValues.isEmpty()) {
				for (String sampleValue : sampleValues) {
					addSampleValues(sampleValue);
				}
			}

			// Save entity
			saveEntity();

			logger.info("Successfully created entity with additional parameters: " + entityName);
			return true;

		} catch (Exception e) {
			logger.error("Failed to create entity with additional parameters: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Validate entity creation success
	 */
	public boolean validateEntityCreationSuccess() {
		try {
			logger.info("Validating entity creation success");

			// Wait for success message or entity list update
			page.waitForSelector(Create_Entities_Locators.entitySuccessMessage,
					new Page.WaitForSelectorOptions().setTimeout(10000));

			String successMessage = page.textContent(Create_Entities_Locators.entitySuccessMessage);
			boolean isSuccess = successMessage != null && successMessage.contains("success");

			logger.info("Entity creation validation result: " + isSuccess);
			return isSuccess;

		} catch (Exception e) {
			logger.error("Failed to validate entity creation: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Search for entity by name
	 */
	public boolean searchEntity(String entityName) {
		try {
			logger.info("Searching for entity: " + entityName);

			page.waitForSelector(Create_Entities_Locators.entitySearchInput,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.fill(Create_Entities_Locators.entitySearchInput, entityName);
			page.press(Create_Entities_Locators.entitySearchInput, "Enter");

			// Wait for search results
			page.waitForTimeout(2000);

			// Check if entity is found
			boolean entityFound = page.locator("//div[contains(text(),'" + entityName + "')]").isVisible();

			logger.info("Entity search result: " + entityFound);
			return entityFound;

		} catch (Exception e) {
			logger.error("Failed to search entity: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Delete entity by name
	 */
	public boolean deleteEntity(String entityName) {
		try {
			logger.info("Deleting entity: " + entityName);

			// Search for entity first
			if (!searchEntity(entityName)) {
				logger.warn("Entity not found for deletion: " + entityName);
				return false;
			}

			// Click delete button for the entity
			page.click("//div[contains(text(),'" + entityName + "')]/ancestor::tr//button[@aria-label='Delete']");

			// Confirm deletion
			page.waitForSelector(Create_Entities_Locators.confirmDeleteButton,
					new Page.WaitForSelectorOptions().setTimeout(5000));
			page.click(Create_Entities_Locators.confirmDeleteButton);

			logger.info("Successfully deleted entity: " + entityName);
			return true;

		} catch (Exception e) {
			logger.error("Failed to delete entity: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Generate random entity name for testing
	 */
	public String generateRandomEntityName() {
		Random random = new Random();
		return "TestEntity_" + System.currentTimeMillis() + "_" + random.nextInt(1000);
	}

	/**
	 * Complete entity creation workflow
	 */
	public boolean completeEntityCreationWorkflow(String entityName, String entityDescription, String entityType,
			String mappedIntent) {
		try {
			logger.info("Starting complete entity creation workflow");

			boolean entityCreated = createEntity(entityName, entityDescription, entityType, mappedIntent, null, null);

			if (entityCreated) {
				boolean validationSuccess = validateEntityCreationSuccess();
				logger.info("Entity creation workflow completed successfully: " + validationSuccess);
				return validationSuccess;
			}

			return false;

		} catch (Exception e) {
			logger.error("Entity creation workflow failed: " + e.getMessage());
			return false;
		}
	}
}