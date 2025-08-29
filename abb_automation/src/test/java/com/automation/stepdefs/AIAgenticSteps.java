package com.automation.stepdefs;

import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.automation.config.Configuration;
import com.automation.locators.AIAgentic_Locators;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.LoginPage;
import com.automation.pages.TestContext;
import com.automation.pages.genericWorkspaceCreationLogicPage;
import com.automation.utils.TabNavigationHelper;
import com.automation.pages.AIAgenticPage;
import com.automation.pages.AIAgentsPage;
import com.automation.pages.CreateIntentPagePlaywright;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import io.cucumber.datatable.DataTable;
import java.util.List;
import java.util.Map;

import java.io.IOException;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

/**
 * Step definitions for AI Agent functionality
 */
public class AIAgenticSteps {

	private static final Logger logger = LoggerFactory.getLogger(AIAgenticSteps.class);

	private final LoginPage loginPage;
	private final GenericWorkspacePage workspacePage;
	private final CreateIntentPagePlaywright intentPage;
	private final TestContext testContext;
	private final TabNavigationHelper tabNavigationHelper;
	private final genericWorkspaceCreationLogicPage genericWorkspacePageCreationLogicPage;
	private final AIAgenticPage agenticPage;
	private Scenario scenario;

	/**
	 * Constructor for dependency injection. PicoContainer will inject the
	 * TestContext instance.
	 * 
	 * @param testContext The test context containing the Page instance
	 */
	public AIAgenticSteps(TestContext testContext) {
		// Use singleton TestContext to ensure data consistency
		this.testContext = testContext != null ? testContext : TestContext.getCurrentInstance();
		logger.info("AIAgenticSteps initialized with TestContext for thread: {}", Thread.currentThread().getId());

		this.loginPage = new LoginPage(this.testContext.getPage());
		this.workspacePage = new GenericWorkspacePage(this.testContext.getPage(), this.testContext);
		this.intentPage = new CreateIntentPagePlaywright(this.testContext.getPage());
		this.tabNavigationHelper = new TabNavigationHelper(this.testContext.getPage());
		this.genericWorkspacePageCreationLogicPage = new genericWorkspaceCreationLogicPage(this.testContext.getPage(),
				this.testContext);
		this.agenticPage = new AIAgenticPage(this.testContext.getPage(), this.testContext);
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		this.scenario = scenario;
	}

	@And("I click on the {string} button")
	public void user_Clicks_On_The_Get_Started_Button(String btnName) {
		boolean result = genericWorkspacePageCreationLogicPage.clickOnGetStartedButton(btnName);
		Assert.assertTrue(result, "Tab is selected");
	}

	@And("I observe the {string} button")
	public void user_Observe_On_The_Button(String btnName) {
		boolean result = genericWorkspacePageCreationLogicPage.observeOnTheButton(btnName);
		Assert.assertTrue(result, "Button is enabled");
	}

	@And("I observe the {string} text is displayed")
	public void user_Observe_On_The_Text_Is_Displayed(String btnName) {
		boolean result = genericWorkspacePageCreationLogicPage.observeOnTheText(btnName);
		Assert.assertTrue(result, "Text is Visible");
	}

	@And("I observe the {string} skill text is displayed")
	public void user_Observe_On_The_Skill_Text_Is_Displayed(String btnName) {
		String result = genericWorkspacePageCreationLogicPage
				.observeTheInvalidSkillNameOnlyAlphanumericAndSpacesAreAllowedTextIsDisplayed();
		Assert.assertEquals(result, btnName);
	}

	@Given("I am on the {string} section")
	public void user_navigates_to_the_AI_Agents_sub_tab(String subTabName) {
		boolean result = agenticPage.clicksOnTheAiAgentSubTab(subTabName);
		Assert.assertTrue(result, "" + subTabName + " is selected");
	}

	@When("I enter {string} in the {string} Field")
	public void user_enters_text_in_the_agent_Name_Field(String NameToBeEntered, String FieldToBeEntered) {
		boolean result = agenticPage.enterTextInTheAgentNameField(NameToBeEntered, FieldToBeEntered);
		Assert.assertTrue(result, "" + NameToBeEntered + " is entered");
	}

//	@When("I enter {string} in the {string} field")
//	public void user_enters_text_in_any_field(String text, String fieldName) {
//		boolean result = agenticPage.enterTextInAnyField(text, fieldName);
//		Assert.assertTrue(result, "" + text + " is entered in " + fieldName);
//	}

	@Then("it should show error message as {string}")
	public void user_able_to_view_error_message(String errorvalidation) {
		String result = agenticPage.showErrorMessageAs(errorvalidation);
		System.err.println("Expected Error message as :" + errorvalidation);
		System.err.println("Actual Error message as :" + result);

		// Comprehensive character normalization for comparison
		String normalizedExpected = normalizeText(errorvalidation);
		String normalizedActual = result != null ? normalizeText(result) : null;

		// Compare normalized strings
		Assert.assertEquals(normalizedActual, normalizedExpected, "Error message validation failed");
	}

	/**
	 * Normalizes text by replacing various Unicode characters with standard ASCII
	 * equivalents Handles apostrophes, quotes, and other common encoding variations
	 */
	private String normalizeText(String text) {
		if (text == null)
			return null;

		return text
				// Normalize apostrophes - handle all possible variations
				.replace("'", "'") // curly apostrophe to straight
				.replace("'", "'") // smart apostrophe to straight
				.replace("'", "'") // other apostrophe variants
				.replace("\u2018", "'") // smart quote to apostrophe
				.replace("\u2019", "'") // smart quote to apostrophe
				// Normalize quotes
				.replace("\u201C", "\"") // curly quotes to straight
				.replace("\u201D", "\"") // curly quotes to straight
				.replace("\u2018", "\"") // smart quotes to straight
				.replace("\u2019", "\"") // smart quotes to straight
				// Normalize dashes
				.replace("\u2013", "-") // en dash to hyphen
				.replace("\u2014", "-") // em dash to hyphen
				// Remove extra whitespace
				.trim();
	}

	@Then("it should accept the character with Agent name Field")
	public void user_able_to_accept_the_character_with_agent_name_field() {
		boolean result = agenticPage.areAgentNameErrorsNotVisible();
		Assert.assertTrue(result, "Error message is displayed");
	}

	@Then("it should accept the character with Greeting Message Field")
	public void user_able_to_accept_the_character_with_greeting_message_field() {
		boolean result = agenticPage.areGreetingMessageErrorsNotVisible();
		Assert.assertTrue(result, "Error message is displayed");
	}

	@And("I am on the {string} sub tab")
	public void user_Navigates_To_The_AI_Sub_tab(String tab) {
		boolean result = agenticPage.clickAISubTabByName(tab);
		Assert.assertTrue(result, "Tab is selected");
	}

	@When("I locate the {string} options")
	public void user_able_to_view_dropdown(String dropdown) {
		boolean result = agenticPage.userAbleToViewTheDropDown(dropdown);
		Assert.assertTrue(result, "Dropdown is visible");
	}

	@Then("dropdown should display {string} as {string}")
	public void user_able_to_view_the_dropdown_values(String values, String val) {
		boolean result = agenticPage.userAbleToViewTheDropDownvalues(values, val);
		Assert.assertTrue(result, "Dropdown is visible");
	}

	@Then("dropdown should display as {string}")
	public void user_able_to_view_the_use_emoticons(String values) {
		boolean result = agenticPage.userAbleToViewTheDropDownvalues(values);
		Assert.assertTrue(result, "Dropdown is visible");
	}

	@Then("dropdown should display {string} as {string} subtext")
	public void user_able_to_view_the_behavior_dropdown_values_subtext(String values, String val) {
		boolean result = agenticPage.userAbleToViewTheDropDownSubValues(values, val);
		Assert.assertTrue(result, "Dropdown is visible");
	}

	@And("I click on the back button")
	public void user_click_on_back_button_from_preview_page() {
		boolean result = agenticPage.clicksOnTheBackButtonPreviewPage();
		Assert.assertTrue(result, "Preview button is selected");
	}

	@And("I click on the Tools back button")
	public void user_click_on_Tools_back_button_from_preview_page() {
		boolean result = agenticPage.clicksOnToolsBackButton();
		Assert.assertTrue(result, "Preview button is selected");
	}

	@When("verify {string} tab is enabled")
	public void user_verify_tab_is_enabled(String tabName) {
		boolean result = agenticPage.skillTabIsEnabled(tabName);
		Assert.assertTrue(result, "tab is enabled");
	}

	@When("verify {string} tab is disabled")
	public void user_verify_tab_is_disabled(String tabName) {
		boolean result = agenticPage.skillTabIsDisabled(tabName);
		Assert.assertTrue(result, "tab is enabled");
	}

	@And("verify user view the {string} as header text in the page")
	public void user_view_the_header_text_in_the_page(String headerText) {
		boolean result = agenticPage.headerText(headerText);
		Assert.assertTrue(result, "tab is enabled");
	}

	@And("verify user view the {string} as text in the Personality page")
	public void user_view_the_text_in_the_page(String headerText) {
		boolean result = agenticPage.textIsVisible(headerText);
		Assert.assertTrue(result, "text is displayed");
	}

	@And("success prompt should display with the agent name {string}")
	public void skill_success_prompt_is_displayed_with_agent_name(String agentName) {
		boolean result = agenticPage.textIsVisible(agentName);
		Assert.assertTrue(result, "text is displayed");
	}

	@And("success prompt should display the subtext as {string}")
	public void skill_success_prompt_is_displayed_with_agent_name_subtext(String agentName) {
		boolean result = agenticPage.textIsVisible(agentName);
		Assert.assertTrue(result, "text is displayed");
	}

	@When("the user search for the workspace for AIAgentic")
	public void user_search_for_agentic_workspace() {
		boolean result = agenticPage.searchAgenticWorkspace();
		Assert.assertTrue(result, "Workspace is found!!!!");
	}

	/**
	 * Step definition to find and reuse an existing workspace This method searches
	 * for an existing workspace without creating a new one
	 */
	@When("the user finds and reuses existing workspace for AIAgentic")
	public void user_finds_and_reuses_existing_workspace() {
		logger.info("Attempting to find and reuse existing workspace for AIAgentic");

		try {
			// First, try to get the workspace name from shared data
			String workSpace = testContext.getSharedData("AIAgenticWorkspaceName", String.class);

			if (workSpace == null || workSpace.trim().isEmpty()) {
				logger.warn(
						"No existing workspace found in shared data, attempting to search for any AI_Agentic workspace");

				// If no workspace in shared data, try to search for any existing workspace
				// Navigate to workspace search
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.click();
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.fill("");
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.fill("AI_Agentic");
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.press("Enter");

				// Wait for search results
				testContext.getPage().waitForTimeout(2000);

				// Try to find any workspace that contains "AI_Agentic"
				Locator workspaceResults = testContext.getPage().locator("text=/.*AI_Agentic.*/i");
				if (workspaceResults.count() > 0) {
					logger.info("Found existing workspace with AI_Agentic in name");
					workspaceResults.first().click();
					return;
				} else {
					logger.error("No existing workspace found with AI_Agentic in name");
					Assert.fail("No existing workspace found to reuse");
				}
			} else {
				logger.info("Found existing workspace name in shared data: {}", workSpace);

				// Search for the specific workspace
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.click();
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.fill("");
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.fill(workSpace);
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.press("Enter");
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.click();
				testContext.getPage()
						.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search workspaces here"))
						.fill(workSpace);
				testContext.getPage().getByText(workSpace).click();

				logger.info("Successfully found and clicked on existing workspace: {}", workSpace);
			}

		} catch (Exception e) {
			logger.error("Exception in user_finds_and_reuses_existing_workspace: " + e.getMessage(), e);
			Assert.fail("Failed to find and reuse existing workspace: " + e.getMessage());
		}
	}

	@When("I click the edit icon")
	public void click_on_edit_icon_in_personality_tab() {
		boolean result = agenticPage.clicksOnTheEditIconPersonalityTab();
		Assert.assertTrue(result, "Workspace is found!!!!");
	}

	@And("Sucess message on saving the personality is displayed")
	public void user_observes_the_success_message_on_saving_personality() {
		boolean result = agenticPage.userAbleToSuccessMessageOnSavingThePersonalityTab();
		Assert.assertTrue(result, "Success Message is displayed");
	}

	@And("Sucess message is displayed")
	public void user_observes_the_success_message() {
		boolean result = agenticPage.userAbleToViewSuccessMessageOnSaving();
		Assert.assertTrue(result, "Success Message is displayed");
	}

	@And("I click on the {string} dropdown")
	public void base_template_dropdown_is_clicked(String base) {
		boolean result = agenticPage.dropdownBaseTemplateIsClicked(base);
		Assert.assertTrue(result, "base tempalte is clicked");
	}

	@And("I click on the {string} text")
	public void clickOnTheText(String text) {
		boolean result = agenticPage.textIsClicked(text);
		Assert.assertTrue(result, "base tempalte is clicked");
	}

	@And("duplicate skill name error message is displayed")
	public void duplicateSkillNameErrorMessageIsDisplayed() {
		boolean result = agenticPage.duplicateSkillNameErrorMessageIsDisplayed();
		Assert.assertTrue(result, "base tempalte is clicked");
	}

	@And("closing the error toast message")
	public void closingTheErrorToastMessage() {
		boolean result = agenticPage.errorToastCloseButton();
		Assert.assertTrue(result, "Error toast is close button");
	}

	@And("closing the error Prompt")
	public void closingTheErrorPrompt() {
		boolean result = agenticPage.promptCloseButton();
		Assert.assertTrue(result, "closing the error prompt");
	}

	@And("{string} Instruction field is clicked")
	public void instructionFieldToBeClicked(String Name) {
		boolean result = agenticPage.instructionFieldIsClicked(Name);
		Assert.assertTrue(result, "Assistant Name Is Displayed");
	}

	@And("Instruction field is displayed with {string} is displayed")
	public void instructionFieldIsDisplayed(String Name) {
		boolean result = agenticPage.instructionFieldWithTextIsDisplayed(Name);
		Assert.assertTrue(result, "Assistant Name Is Displayed");
	}

	@And("Instructions fields close button")
	public void instructionFieldCloseButtonOnClick() {
		boolean result = agenticPage.instructionFieldsCloseButton();
		Assert.assertTrue(result, "fields are closed");
	}

	@And("verify {string} text is disabled")
	public void textIsInEnabledStatus(String Name) {
		boolean result = agenticPage.textIsDisabled(Name);
		Assert.assertTrue(result, "fields are closed");
	}

	@And("clear prompt button is clicked")
	public void clearPromptButtonIsClicked() {
		boolean result = agenticPage.clearPromptButtonIsClicked();
		Assert.assertTrue(result, "Clear Prompt is Clicked");
	}

	@And("text entered in the Instruction field of {string} with character count as {string}")
	public void enterTextInTheInstructionField(String Number, String generatedTextNumber) {
		boolean result = agenticPage.enterTextInTheInstructionField(Number, generatedTextNumber);
		Assert.assertTrue(result, "Text Entered In The Instruction Field");
	}

	@And("text entered in the Instruction field of {string} with character as {string}")
	public void enterTextInTheInstructionFields(String Number, String generatedTextNumber) {
		boolean result = agenticPage.enterTextInTheInstructionFields(Number, generatedTextNumber);
		Assert.assertTrue(result, "Text Entered In The Instruction Field");
	}

	@And("Instruction field add button button is invisible")
	public void instructionFieldAddPromptButtonIsInvisible() {
		boolean result = agenticPage.instructionFieldAddButtonShouldBeInVisible();
		Assert.assertTrue(result, "add button should be invisible");
	}

	@And("Instruction field clear prompt button is displayed")
	public void instructionFieldClearPromptButtonIsDisplayed() {
		boolean result = agenticPage.instructionFieldClearPromptButtonIsDisplayed();
		Assert.assertTrue(result, "Clear Prompt Button is displayed");
	}

	@And("Instruction field clear prompt button is clicked")
	public void instructionFieldAddPromptButtonIsClicked() {
		boolean result = agenticPage.instructionFieldClearPromptButtonIsClicked();
		Assert.assertTrue(result, "Clear Prompt Button is Clicked");
	}

	@And("text entered in the {string} Text Instruction field of {string} with character as {string}")
	public void enterTextInToolTextInstructionFields(String Fields, String Number, String generatedTextNumber) {
		boolean result = agenticPage.enterTextInstructionFieldsText(Fields, Number, generatedTextNumber);
		Assert.assertTrue(result, "Text Entered In The Instruction Fields");
	}

	@And("click on instruction fields of {string}")
	public void observethetextboxinthefieldhasmultipletextbox(String fieldName) {
		boolean result = agenticPage.clickOnTheTextInstructionField(fieldName);
		Assert.assertTrue(result, "instruction fields is clicked");
	}

	@And("observe the text box in the field has multiple text box")
	public void observethetextboxinthefieldhasmultipletextbox() {
		boolean result = agenticPage.multipleListBoxFieldInThePrompt();
		Assert.assertTrue(result, "Multiple Text Box In The Instruction Fields");
	}
	
	@And("click on the delete button in the text box in the field has multiple text box")
	public void clickonthedeletebuttontextboxinthefieldhasmultipletextbox() {
		boolean result = agenticPage.clickOnDeleteIconInListBoxFieldInThePrompt();
		Assert.assertTrue(result, "Click on the Delete button in the Multiple Text Box In The Instruction Fields");
	}

	@Then("User should be able to view the serial number for the saved instructions count as {string}")
	public void viewTheSerialNumberForTheSavedInstructionsRulesCount(String number) {
		boolean result = agenticPage.multipleListBoxFieldInThePromptWithSerialNumber(number);
		Assert.assertTrue(result, "Serial Count in Instruction Fields should be displayed");
	}

	@And("error text message should be displayed as {string}")
	public void errorTextMessageShouldBeDisplayed(String text) {
		boolean result = agenticPage.errorTextMessageShouldBeDisplayed(text);
		Assert.assertTrue(result, "Error Text is Displayed In The Instruction Field");
	}

	@Then("I should see a list of available tools as {string}")
	public void listOfAvailableToolShouldBeDisplayed(String text) {
		boolean result = agenticPage.toolListShouldbeDisplayed(text);
		Assert.assertTrue(result, "List of Tool displayed");
	}

	@When("I select a {string} tool from the list")
	public void selectTheToolFromTheList(String tools) {

	}

	@Then("the selected tool should be inserted into the field")
	public void selectTheToolFromTheListShouldBeInsertedIntoTheField(String tools) {

	}

	@And("the {string} tool should be displayed as a chip below the field")
	public void toolShouldBeDisplayedAsChipBelowTheField(String toolsName) {
		boolean result = agenticPage.toolShouldbeDisplayedAsChip(toolsName);
		Assert.assertTrue(result, "List of Tool displayed as chip");
	}

	@And("click tag {string} from the {string} tools dropdown")
	public void tagSelectionFromTheTools(String tag, String Tools) {
		boolean result = agenticPage.tagSelectionFromTheTools(tag, Tools);
		Assert.assertTrue(result, "selection of tags from tool is selected");
	}

	@And("click dropdown from the {string} tools dropdown with tag as {string}")
	public void tagSelectedFromTheTools(String Tools, String Tag) {
		boolean result = agenticPage.clickDropdownInTheTool(Tools, Tag);
		Assert.assertTrue(result, "dropdown tool is selected");
	}

	@When("I create the following skills:")
	public void createSkills(DataTable dataTable) {
		List<Map<String, String>> skills = dataTable.asMaps();
		for (Map<String, String> row : skills) {
			String skillName = row.get("skillName");
			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Add Skill");
			agenticPage.enterTextInTheAgentNameField(skillName, "Name");
			agenticPage.dropdownBaseTemplateIsClicked("Base Template (Optional)");
			agenticPage.textIsClicked("Travel Assistant Agent");
			genericWorkspacePageCreationLogicPage.observeOnTheButton("Generate Generate Instructions");
			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Generate Generate Instructions");
			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Save");
			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Skip");
		}
	}

	@And("hovering on skills button observe the Max skills allowed text is displayed")
	public void hoveringOnSkillsButton() {
		boolean result = genericWorkspacePageCreationLogicPage.hoverAddSkillAndVerifyTooltip();
		Assert.assertTrue(result, "hovering On Button");

	}

	@When("I click on the saved skill to edit it")
	public void clickOnEditIconIntheSavedSkill() {
		boolean result = agenticPage.clicksOnTheEditIconInTheSavedSkills();
		Assert.assertTrue(result, "edit on Skill is done");
	}

	@Then("verify {string} button is enabled")
	public void verifyButtonIsEnabled(String btnName) {
		boolean result = agenticPage.isButtonEnabled(btnName);
		Assert.assertTrue(result, "Button is enabled");
	}

	@Then("verify {string} button is disabled")
	public void verifyButtonIsDisabled(String btnName) {
		boolean result = agenticPage.isButtonDisabled(btnName);
		Assert.assertTrue(result, "Button is disabled");
	}

	@When("I validate the following tool names:")
	public void validateToolNames(DataTable dataTable) {
		List<Map<String, String>> toolNames = dataTable.asMaps();
		for (Map<String, String> row : toolNames) {
			String toolName = row.get("tool_name");
			String expectedError = row.get("expected_result");
			agenticPage.enterTextInTheAgentNameField(toolName, "Name");

			String result = agenticPage.showErrorMessageAs(expectedError);
			System.err.println("Expected Error message as :" + expectedError);
			System.err.println("Actual Error message as :" + expectedError);

			// Comprehensive character normalization for comparison
			String normalizedExpected = normalizeText(expectedError);
			String normalizedActual = result != null ? normalizeText(result) : null;

			// Compare normalized strings
			Assert.assertEquals(normalizedActual, normalizedExpected, "Error message validation failed");
		}
	}

	@When("I click on the {string} radio button")
	public void user_Clicks_On_The_Radio_Button(String btnName) {
		boolean result = genericWorkspacePageCreationLogicPage.clickOnRadioButton(btnName);
		Assert.assertTrue(result, "Radio button is selected");
	}

	@And("Loader should be invisible")
	public void user_Should_See_Loader_Is_Invisible() {
		boolean result = genericWorkspacePageCreationLogicPage.loaderShouldBeInVisible();
		Assert.assertTrue(result, "Tab is selected");
	}

	@And("click on the by testid as {string}")
	public void click_On_The_By_Testid(String id) {
		boolean result = genericWorkspacePageCreationLogicPage.clickOnByTestID(id);
		Assert.assertTrue(result, "Tab is selected");
	}

	@And("I observe the {string} text is displayed in the Prompt")
	public void observe_The_Text_Is_Displayed_In_The_Prompt(String text) {
		boolean result = genericWorkspacePageCreationLogicPage.observeTheTextIsVisible(text);
		Assert.assertTrue(result, "Text is displayed!!!!");
	}

	@And("Tool name and description with system tool is displayed as {string}")
	public void tool_Name_And_Description_With_System_Tool_Is_Displayed(String text) {
		boolean result = genericWorkspacePageCreationLogicPage.verifyTextIsVisible(text);
		Assert.assertTrue(result, "Text is displayed!!!!");
	}

	@When("I enter the json in the Input Schema text field")
	public void enterTheJsonInTheInputSchemaTextField() {
		boolean result = agenticPage.enterTheJsonInTheInputSchema();
		Assert.assertTrue(result, "Entered the Input Schema in the field");
	}

	@When("I enter the json in the Output Schema text field")
	public void enterTheJsonInTheOutputSchemaTextField() {
		boolean result = agenticPage.enterTheJsonInTheOutputSchema();
		Assert.assertTrue(result, "Entered the Output Schema in the field");
	}

	@When("I enter the curl in the Sample Request text field")
	public void enterTheCurlInTheSampleRequestTextField() {
		boolean result = agenticPage.enterTheCurlInTheSampleRequest();
		Assert.assertTrue(result, "Entered the sample request in the field");
	}

	@When("I enter the curl in the Sample Respone text field")
	public void enterTheCurlInTheSampleResponseTextField() {
		boolean result = agenticPage.enterTheCurlInTheSampleResponse();
		Assert.assertTrue(result, "Entered the sample request in the field");
	}

	@When("I enter the tool code in the tool code generator text field")
	public void enterTheToolCodeInTheToolCodeGeneratorTextField() {
		boolean result = agenticPage.enterTheToolCodeGenerator();
		Assert.assertTrue(result, "Entered the Tool Code in the field");
	}

	@When("I enter the sample request in the test button field")
	public void enterTheSampleRequestInTheTestButtonField() {
		boolean result = agenticPage.enterTheSampleRequestInTestButton();
		Assert.assertTrue(result, "Entered the Test button request in the field");
	}

	@And("I observe the {string} text is displayed in the prompt")
	public void observeTheTextIsDisplayedInThePrompt(String Text) {
		boolean result = agenticPage.observeTheTextIsVisibleInPrompt(Text);
		Assert.assertTrue(result, "Text is Displayed");
	}

	@When("I observe the {string} exact button")
	public void observeTheStringExactButton(String Text) {
		boolean result = agenticPage.exactValueOfButtonIsVisible(Text);
		Assert.assertTrue(result, "Text is Displayed");
	}

	@And("I click on the {string} exact button")
	public void clickTheStringExactButton(String Text) {
		boolean result = agenticPage.exactValueOfButtonIsClickable(Text);
		Assert.assertTrue(result, "Text is Displayed");
	}

	@And("I observe the {string} duplicate tool text is displayed")
	public void user_Observe_On_The_Duplicate_Tool_Text_Is_Displayed(String btnName) {
		String result = genericWorkspacePageCreationLogicPage
				.observeTheInvalidSkillNameOnlyAlphanumericAndSpacesAreAllowedTextIsDisplayed();
		Assert.assertEquals(result, btnName);
	}

	@When("As a user wants to create multiple tools")
	public void user_Wants_To_Create_Multiple_Tools(DataTable dataTable) {
		List<Map<String, String>> tools = dataTable.asMaps(String.class, String.class);

		for (Map<String, String> row : tools) {
			String toolName = row.get("ToolName");
			String toolDescription = row.get("ToolDescription");

			agenticPage.clickAISubTabByName("Tools");
			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Add Tool");
			agenticPage.enterTextInTheAgentNameField(toolName, "Name");
			agenticPage.enterTextInTheAgentNameField(toolDescription, "Description");

			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Enhance with AI Generate Tool");
			genericWorkspacePageCreationLogicPage.loaderShouldBeInVisible();
			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Confirm");
//			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("API Specifications Share API");
//			genericWorkspacePageCreationLogicPage.clickOnRadioButton("API Sample request & response");
//
//			agenticPage.enterTheCurlInTheSampleRequest();
//			agenticPage.enterTheCurlInTheSampleResponse();

			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Tool Code Generate tool code");
			agenticPage.exactValueOfButtonIsClickable("Generate tool code");
			genericWorkspacePageCreationLogicPage.loaderShouldBeInVisible();
			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Confirm");
			genericWorkspacePageCreationLogicPage.clickOnGetStartedButton("Save Tool");

			agenticPage.userAbleToSuccessMessageOnSavingThePersonalityTab();
			agenticPage.clicksOnToolsBackButton();
		}
	}

	@And("Click on the edit icon on the skill tile")
	public void click_On_The_Edit_Icon_On_The_Skill_Tile() {
		boolean result = agenticPage.clicksOnEditIconSkillListPage();
		Assert.assertTrue(result, "Edit Icon is Clicked");
	}
}