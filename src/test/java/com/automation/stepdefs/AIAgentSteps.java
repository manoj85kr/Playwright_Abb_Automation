package com.automation.stepdefs;

import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.automation.config.Configuration;
import com.automation.locators.AIAgentic_Locators;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.LoginPage;
import com.automation.pages.TestContext;
import com.automation.pages.AIAgentsPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.IOException;

/**
 * Step definitions for AI Agent functionality
 */
public class AIAgentSteps {

	private static final Logger logger = LoggerFactory.getLogger(AIAgentSteps.class);

	private final LoginPage loginPage;
	private final GenericWorkspacePage workspacePage;
	private final AIAgentsPage aiAgentsPage;
	private final TestContext testContext;

	private Scenario scenario;

	/**
	 * Constructor for dependency injection. PicoContainer will inject the
	 * TestContext instance.
	 * 
	 * @param testContext The test context containing the Page instance
	 */
	public AIAgentSteps(TestContext testContext) {
		this.testContext = testContext;
		this.loginPage = new LoginPage(testContext.getPage());
		this.workspacePage = new GenericWorkspacePage(testContext.getPage(), testContext);
		this.aiAgentsPage = new AIAgentsPage(testContext.getPage());
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		this.scenario = scenario;
	}

	@Given("the user is logged into the AI agent application")
	public void the_user_is_logged_into_the_ai_agent_application() throws Exception {
		logger.info("==> STEP: the user is logged into the AI agent application");
		loginPage.navigateToLoginPage();
		loginPage.login(Configuration.getInstance().getProperty("userName"),
				Configuration.getInstance().getProperty("passWord"));
		logger.info("<== STEP: the user is logged into the AI agent application");
	}

	@And("the user clicks on the {string} button")
	public void the_user_clicks_on_the_button(String buttonName) throws Exception {
		logger.info("==> STEP: the user clicks on the '{}' button", buttonName);
		boolean result = aiAgentsPage.clickButton(buttonName);
		Assert.assertTrue(result, "Failed to click " + buttonName + " button");
		logger.info("<== STEP: the user clicks on the '{}' button", buttonName);
	}

//    @When("the user clicks on the Create Workspace button")
//    public void the_user_clicks_on_the_create_workspace_button() throws Exception {
//        logger.info("==> STEP: the user clicks on the Create Workspace button");
//        boolean result = workspacePage.clicksOnTheCreateWorkspaceButton();
//        Assert.assertTrue(result, "Failed to click Create Workspace button");
//        logger.info("<== STEP: the user clicks on the Create Workspace button");
//    }
//
//    @When("the user creates a workspace")
//    public void the_user_creates_a_workspace() throws Exception {
//        logger.info("==> STEP: the user creates a workspace");
//        boolean result = workspacePage.userCreatesWorkspace();
//        Assert.assertTrue(result, "Failed to create workspace");
//        logger.info("<== STEP: the user creates a workspace");
//    }
//
//    @When("the user navigates to content tab and creates category {string}")
//    public void the_user_navigates_to_content_tab_and_creates_category(String categoryName) throws Exception {
//        logger.info("==> STEP: the user navigates to content tab and creates category '{}'", categoryName);
//        boolean result = workspacePage.workspaceContentNavigationCreation(categoryName);
//        Assert.assertTrue(result, "Failed to navigate to content tab or create category");
//        logger.info("<== STEP: the user navigates to content tab and creates category '{}'", categoryName);
//    }
//
//    @When("the user adds a link to the workspace")
//    public void the_user_adds_a_link_to_the_workspace() throws Exception {
//        logger.info("==> STEP: the user adds a link to the workspace");
//        boolean result = workspacePage.theUserAddsLinkToTheWorkspace();
//        Assert.assertTrue(result, "Failed to add link to workspace");
//        logger.info("<== STEP: the user adds a link to the workspace");
//    }
//
//    @Then("the workspace status should be {string}")
//    public void the_workspace_status_should_be(String expectedStatus) throws Exception {
//        logger.info("==> STEP: the workspace status should be '{}'", expectedStatus);
//        boolean result = workspacePage.isWorkspaceStatusReady();
//        Assert.assertTrue(result, "Workspace status did not become Ready");
//        logger.info("<== STEP: the workspace status should be '{}'", expectedStatus);
//    }

	@And("the user naviagtes to the {string} tab")
	public void the_user_navigates_to_the_tab(String tabName) throws Exception {
		logger.info("==> STEP: the user navigates to the '{}' tab", tabName);
		boolean result = aiAgentsPage.navigateToTab(tabName);
		Assert.assertTrue(result, "Failed to navigate to " + tabName + " tab");
		logger.info("<== STEP: the user navigates to the '{}' tab", tabName);
	}

	@And("the user clicks on the {string} button to navigate to the agent personality tab")
	public void the_user_clicks_on_the_button_to_navigate_to_the_agent_personality_tab(String buttonName) throws Exception {
		logger.info("==> STEP: the user clicks on the '{}' button to navigate to the agent personality tab", buttonName);
		boolean result = aiAgentsPage.clickButton(buttonName);
		Assert.assertTrue(result, "Failed to click " + buttonName + " button");
		logger.info("<== STEP: the user clicks on the '{}' button to navigate to the agent personality tab", buttonName);
	}

	@And("the user creates Agent personality tab")
	public void the_user_creates_agent_personality_tab() throws Exception {
		logger.info("==> STEP: the user creates Agent personality tab");
		boolean result = aiAgentsPage.createAgentPersonality();
		Assert.assertTrue(result, "Failed to create Agent personality");
		logger.info("<== STEP: the user creates Agent personality tab");
	}

	@And("the user able to create a skill in skill tab")
	public void the_user_able_to_create_a_skill_in_skill_tab() throws Exception {
		logger.info("==> STEP: the user able to create a skill in skill tab");
		boolean result = aiAgentsPage.createSkillInSkillTab();
		Assert.assertTrue(result, "Failed to create skill in skill tab");
		logger.info("<== STEP: the user able to create a skill in skill tab");
	}

	@And("the user able to view the status as {string}")
	public void the_user_able_to_view_the_status_as(String expectedStatus) throws Exception {
		logger.info("==> STEP: the user able to view the status as '{}'", expectedStatus);
		boolean result = aiAgentsPage.verifyStatus(expectedStatus);
		Assert.assertTrue(result, "Status verification failed for " + expectedStatus);
		logger.info("<== STEP: the user able to view the status as '{}'", expectedStatus);
	}

	// Additional helper methods for AI Agent functionality
	@And("the user fills agent name as {string}")
	public void the_user_fills_agent_name_as(String agentName) throws Exception {
		logger.info("==> STEP: the user fills agent name as '{}'", agentName);
		boolean result = aiAgentsPage.fillAgentName(agentName);
		Assert.assertTrue(result, "Failed to fill agent name");
		logger.info("<== STEP: the user fills agent name as '{}'", agentName);
	}

	@And("the user selects behavior as {string}")
	public void the_user_selects_behavior_as(String behavior) throws Exception {
		logger.info("==> STEP: the user selects behavior as '{}'", behavior);
		boolean result = aiAgentsPage.selectBehavior(behavior);
		Assert.assertTrue(result, "Failed to select behavior");
		logger.info("<== STEP: the user selects behavior as '{}'", behavior);
	}

	@And("the user selects language style as {string}")
	public void the_user_selects_language_style_as(String languageStyle) throws Exception {
		logger.info("==> STEP: the user selects language style as '{}'", languageStyle);
		boolean result = aiAgentsPage.selectLanguageStyle(languageStyle);
		Assert.assertTrue(result, "Failed to select language style");
		logger.info("<== STEP: the user selects language style as '{}'", languageStyle);
	}

	@And("the user selects use emoticons as {string}")
	public void the_user_selects_use_emoticons_as(String emoticonOption) throws Exception {
		logger.info("==> STEP: the user selects use emoticons as '{}'", emoticonOption);
		boolean result = aiAgentsPage.selectUseEmoticons(emoticonOption);
		Assert.assertTrue(result, "Failed to select use emoticons");
		logger.info("<== STEP: the user selects use emoticons as '{}'", emoticonOption);
	}

	@And("the user fills additional remarks as {string}")
	public void the_user_fills_additional_remarks_as(String additionalRemarks) throws Exception {
		logger.info("==> STEP: the user fills additional remarks as '{}'", additionalRemarks);
		boolean result = aiAgentsPage.fillAdditionalRemarks(additionalRemarks);
		Assert.assertTrue(result, "Failed to fill additional remarks");
		logger.info("<== STEP: the user fills additional remarks as '{}'", additionalRemarks);
	}

	@And("the user fills greeting message as {string}")
	public void the_user_fills_greeting_message_as(String greetingMessage) throws Exception {
		logger.info("==> STEP: the user fills greeting message as '{}'", greetingMessage);
		boolean result = aiAgentsPage.fillGreetingMessage(greetingMessage);
		Assert.assertTrue(result, "Failed to fill greeting message");
		logger.info("<== STEP: the user fills greeting message as '{}'", greetingMessage);
	}

	@And("the user clicks on save button")
	public void the_user_clicks_on_save_button() throws Exception {
		logger.info("==> STEP: the user clicks on save button");
		boolean result = aiAgentsPage.clickSaveButton();
		Assert.assertTrue(result, "Failed to click save button");
		logger.info("<== STEP: the user clicks on save button");
	}

	@And("the user should see agent created successfully message")
	public void the_user_should_see_agent_created_successfully_message() throws Exception {
		logger.info("==> STEP: the user should see agent created successfully message");
		boolean result = aiAgentsPage.verifyAgentCreatedSuccessfully();
		Assert.assertTrue(result, "Agent created successfully message not displayed");
		logger.info("<== STEP: the user should see agent created successfully message");
	}

	@And("the user clicks on add skill button")
	public void the_user_clicks_on_add_skill_button() throws Exception {
		logger.info("==> STEP: the user clicks on add skill button");
		boolean result = aiAgentsPage.clickAddSkillButton();
		Assert.assertTrue(result, "Failed to click add skill button");
		logger.info("<== STEP: the user clicks on add skill button");
	}

	@And("the user fills skill name as {string}")
	public void the_user_fills_skill_name_as(String skillName) throws Exception {
		logger.info("==> STEP: the user fills skill name as '{}'", skillName);
		boolean result = aiAgentsPage.fillSkillName(skillName);
		Assert.assertTrue(result, "Failed to fill skill name");
		logger.info("<== STEP: the user fills skill name as '{}'", skillName);
	}

	@And("the user fills skill description as {string}")
	public void the_user_fills_skill_description_as(String skillDescription) throws Exception {
		logger.info("==> STEP: the user fills skill description as '{}'", skillDescription);
		boolean result = aiAgentsPage.fillSkillDescription(skillDescription);
		Assert.assertTrue(result, "Failed to fill skill description");
		logger.info("<== STEP: the user fills skill description as '{}'", skillDescription);
	}

	@And("the user selects base template as {string}")
	public void the_user_selects_base_template_as(String baseTemplate) throws Exception {
		logger.info("==> STEP: the user selects base template as '{}'", baseTemplate);
		boolean result = aiAgentsPage.selectBaseTemplate(baseTemplate);
		Assert.assertTrue(result, "Failed to select base template");
		logger.info("<== STEP: the user selects base template as '{}'", baseTemplate);
	}

	@And("the user selects intent as {string}")
	public void the_user_selects_intent_as(String intent) throws Exception {
		logger.info("==> STEP: the user selects intent as '{}'", intent);
		boolean result = aiAgentsPage.selectIntent(intent);
		Assert.assertTrue(result, "Failed to select intent");
		logger.info("<== STEP: the user selects intent as '{}'", intent);
	}

	@And("the user clicks on generate instructions button")
	public void the_user_clicks_on_generate_instructions_button() throws Exception {
		logger.info("==> STEP: the user clicks on generate instructions button");
		boolean result = aiAgentsPage.clickGenerateInstructionsButton();
		Assert.assertTrue(result, "Failed to click generate instructions button");
		logger.info("<== STEP: the user clicks on generate instructions button");
	}

	@And("the user should see skill created successfully message")
	public void the_user_should_see_skill_created_successfully_message() throws Exception {
		logger.info("==> STEP: the user should see skill created successfully message");
		boolean result = aiAgentsPage.verifySkillCreatedSuccessfully();
		Assert.assertTrue(result, "Skill created successfully message not displayed");
		logger.info("<== STEP: the user should see skill created successfully message");
	}
}