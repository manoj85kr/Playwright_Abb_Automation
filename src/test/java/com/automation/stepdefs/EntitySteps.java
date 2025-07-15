package com.automation.stepdefs;

import org.testng.Assert;
import com.automation.pages.CreateEntitiesPagePlaywright;
import com.automation.pages.TestContext;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.automation.utils.TabNavigationHelper;
import com.microsoft.playwright.Page;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class EntitySteps {

	private final Page page;
	private final CreateEntitiesPagePlaywright entityPage;
	private final TabNavigationHelper tabNavigationHelper;
	private Scenario scenario;
	private final TestContext testContext;

	/**
	 * Constructor for dependency injection. PicoContainer will inject the
	 * TestContext instance.
	 * 
	 * @param testContext The test context containing the Page instance
	 */
	public EntitySteps(TestContext testContext) {
		this.testContext = testContext;
		this.page = testContext.getPage();
		this.entityPage = new CreateEntitiesPagePlaywright(page);
		this.tabNavigationHelper = new TabNavigationHelper(page);
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		this.scenario = scenario;
	}

	@When("the user navigates to the Entities tab")
	public void the_user_navigates_to_the_Entities_tab() throws Exception {
		try {
			tabNavigationHelper.navigateToEntitiesTab();
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user clicks on Create Entity button")
	public void the_user_clicks_on_Create_Entity_button() throws Exception {
		try {
			entityPage.clickCreateEntityButton();
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user fills the entity form with name {string} and description {string}")
	public void the_user_fills_the_entity_form_with_name_and_description(String entityName, String entityDescription)
			throws Exception {
		try {
			entityPage.enterEntityName(entityName);
			entityPage.enterEntityDescription(entityDescription);
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user selects entity type {string}")
	public void the_user_selects_entity_type(String entityType) throws Exception {
		try {
			entityPage.selectEntityType(entityType);
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user maps the entity to intent {string}")
	public void the_user_maps_the_entity_to_intent(String intentName) throws Exception {
		try {
			entityPage.selectMappedIntent(intentName);
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user adds root value {string}")
	public void the_user_adds_root_value(String rootValue) throws Exception {
		try {
			entityPage.enterRootValue(rootValue);
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user adds accepted values {string}")
	public void the_user_adds_accepted_values(String acceptedValues) throws Exception {
		try {
			entityPage.enterAcceptedValues(acceptedValues);
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user sets regex pattern {string}")
	public void the_user_sets_regex_pattern(String regexPattern) throws Exception {
		try {
			entityPage.enterRegexPattern(regexPattern);
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user saves the entity")
	public void the_user_saves_the_entity() throws Exception {
		try {
			entityPage.saveEntity();
		} catch (Exception e) {
			throw e;
		}
	}

	@Then("the entity should be created successfully")
	public void the_entity_should_be_created_successfully() throws Exception {
		boolean result = entityPage.validateEntityCreationSuccess();
		Assert.assertTrue(result, "Entity was not created successfully");
	}

	@When("the user creates an entity with name {string} and description {string}")
	public void the_user_creates_an_entity_with_name_and_description(String entityName, String entityDescription)
			throws Exception {
		boolean result = entityPage.createEntity(entityName, entityDescription, "Intent Related",
				Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName, "test_value", "test_accepted");
		Assert.assertTrue(result, "Failed to create entity");
	}

	@When("the user searches for entity {string}")
	public void the_user_searches_for_entity(String entityName) throws Exception {
		boolean result = entityPage.searchEntity(entityName);
		Assert.assertTrue(result, "Failed to search for entity");
	}

	@When("the user deletes entity {string}")
	public void the_user_deletes_entity(String entityName) throws Exception {
		boolean result = entityPage.deleteEntity(entityName);
		Assert.assertTrue(result, "Failed to delete entity");
	}

	@When("the user expands the additional parameters section")
	public void the_user_expands_the_additional_parameters_section() throws Exception {
		try {
			entityPage.expandAdditionalParameters();
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user adds sample value {string}")
	public void the_user_adds_sample_value(String sampleValue) throws Exception {
		try {
			entityPage.addSampleValues(sampleValue);
		} catch (Exception e) {
			throw e;
		}
	}

	@When("the user completes entity creation workflow with name {string} and description {string}")
	public void the_user_completes_entity_creation_workflow_with_name_and_description(String entityName,
			String entityDescription) throws Exception {
		boolean result = entityPage.completeEntityCreationWorkflow(entityName, entityDescription, "Intent Related",
				Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName);
		Assert.assertTrue(result, "Failed to complete entity creation workflow");
	}
}