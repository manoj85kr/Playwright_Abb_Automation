//package com.automation.stepdefs;
//
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.When;
//import io.cucumber.java.en.Then;
//
//import com.automation.pages.AIAgentsPage;
//import com.automation.pages.GenericWorkspacePage;
//import com.automation.pages.LoginPage;
//import com.automation.pages.TestContext;
//import com.microsoft.playwright.*;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Map;
//
///**
// * Step Definitions for AI Agent Personality Validation using Playwright These
// * steps handle agent personality configuration, name validation, and behavior
// * options
// * 
// * @author AI Agent Test Automation Team
// * @version 1.0.0
// */
//public class AIpersonalitySteps {
//
//	private final LoginPage loginPage;
//	private final GenericWorkspacePage workspacePage;
//	private final AIAgentsPage aiAgentsPage;
//	private final TestContext testContext;
//	private Scenario scenario;
//
//	/**
//	 * Constructor for dependency injection. PicoContainer will inject the
//	 * TestContext instance.
//	 * 
//	 * @param testContext The test context containing the Page instance
//	 */
//	public AIpersonalitySteps(TestContext testContext) {
//		this.testContext = testContext;
//		this.loginPage = new LoginPage(testContext.getPage());
//		this.workspacePage = new GenericWorkspacePage(testContext.getPage(), testContext);
//		this.aiAgentsPage = new AIAgentsPage(testContext.getPage());
//	}
//
//	@Before
//	public void beforeScenario(Scenario scenario) {
//		this.scenario = scenario;
//	}
//
//	// Background Steps
//
//	/**
//	 * Step to create new workspace
//	 */
//	@Given("I have created a new workspace")
//	public void iHaveCreatedANewWorkspace() {
//		try {
//			workspacePage.createNewWorkspace();
//
//			// Wait for workspace creation
//			page.waitForSelector("[data-testid='workspace-created']", new WaitForSelectorOptions().setTimeout(10000));
//			System.out.println("✅ Created new workspace");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to create new workspace: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to navigate to AI Agent tab
//	 */
//	@Given("I am on the {string} tab")
//	public void iAmOnTheAIAgentTab(String tabName) {
//		try {
//			if ("AI Agent".equals(tabName)) {
//				aiAgentPage.navigateToAIAgentTab();
//				// Wait for AI Agent tab to load
//				page.waitForSelector("[data-testid='ai-agent-tab']", new WaitForSelectorOptions().setTimeout(5000));
//				System.out.println("✅ User is on AI Agent tab");
//			}
//		} catch (Exception e) {
//			System.err.println("❌ Failed to navigate to AI Agent tab: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to click on Agent Personality tab
//	 */
//	@Given("I click on the {string} tab")
//	public void iClickOnTheAgentPersonalityTab(String tabName) {
//		try {
//			if ("Agent Personality".equals(tabName)) {
//				agentPersonalityPage.clickAgentPersonalityTab();
//
//				// Wait for Agent Personality tab to load
//				page.waitForSelector("[data-testid='agent-personality-tab']",
//						new WaitForSelectorOptions().setTimeout(5000));
//				System.out.println("✅ Clicked on Agent Personality tab");
//			}
//		} catch (Exception e) {
//			System.err.println("❌ Failed to click Agent Personality tab: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	// Agent Personality Configuration Steps
//
//	/**
//	 * Step to navigate to Agent Personality section
//	 */
//	@Given("I am on the Agent Personality section")
//	public void iAmOnTheAgentPersonalitySection() {
//		try {
//			agentPersonalityPage.navigateToAgentPersonalitySection();
//
//			// Wait for Agent Personality section to load
//			page.waitForSelector("[data-testid='agent-personality-section']",
//					new WaitForSelectorOptions().setTimeout(5000));
//			System.out.println("✅ User is on Agent Personality section");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to navigate to Agent Personality section: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to configure agent personality settings
//	 */
//	@When("I configure the agent personality settings")
//	public void iConfigureTheAgentPersonalitySettings() {
//		try {
//			agentPersonalityPage.configureAgentPersonalitySettings();
//			System.out.println("✅ Configured agent personality settings");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to configure agent personality settings: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify ability to add Agent Personality
//	 */
//	@Then("I should be able to add Agent Personality \\(System Prompt\\) defined at Workspace Level for a single agent")
//	public void iShouldBeAbleToAddAgentPersonalitySystemPromptDefinedAtWorkspaceLevelForASingleAgent() {
//		try {
//			boolean canAddPersonality = agentPersonalityPage.canAddAgentPersonality();
//			Assert.assertTrue("User should be able to add Agent Personality", canAddPersonality);
//			System.out.println("✅ User can add Agent Personality (System Prompt)");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify Agent Personality addition: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	// Agent Name Validation Steps
//
//	/**
//	 * Step to enter agent name
//	 */
//	@When("I enter {string} in the Agent Name Field")
//	public void iEnterAgentNameInTheAgentNameField(String agentName) {
//		try {
//			agentPersonalityPage.enterAgentName(agentName);
//
//			// Wait for input to be processed
//			page.waitForTimeout(1000);
//			System.out.println("✅ Entered agent name: \"" + agentName + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to enter agent name: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to enter string with specific character count
//	 */
//	@When("I enter a string with {int} {string} characters in the Agent Name Field")
//	public void iEnterAStringWithCharactersInTheAgentNameField(int characterCount, String character) {
//		try {
//			String agentName = character.repeat(characterCount);
//			agentPersonalityPage.enterAgentName(agentName);
//
//			// Wait for input to be processed
//			page.waitForTimeout(1000);
//			System.out.println("✅ Entered agent name with " + characterCount + " \"" + character + "\" characters");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to enter agent name with characters: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to leave Agent Name Field blank
//	 */
//	@When("I leave the Agent Name Field blank")
//	public void iLeaveTheAgentNameFieldBlank() {
//		try {
//			agentPersonalityPage.clearAgentNameField();
//			System.out.println("✅ Left Agent Name Field blank");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to clear Agent Name Field: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify error message
//	 */
//	@Then("it should show error message as {string}")
//	public void itShouldShowErrorMessageAs(String errorMessage) {
//		try {
//			// Wait for error message to appear
//			page.waitForSelector("[data-testid='error-message']", new WaitForSelectorOptions().setTimeout(3000));
//
//			String actualErrorMessage = agentPersonalityPage.getAgentNameErrorMessage();
//			Assert.assertTrue("Error message should contain: " + errorMessage,
//					actualErrorMessage.contains(errorMessage));
//			System.out.println("✅ Error message displayed: \"" + errorMessage + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify error message: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify agent name acceptance
//	 */
//	@Then("it should accept the character with Agent name Field")
//	public void itShouldAcceptTheCharacterWithAgentNameField() {
//		try {
//			boolean isNameAccepted = agentPersonalityPage.isAgentNameAccepted();
//			Assert.assertTrue("Agent name should be accepted", isNameAccepted);
//			System.out.println("✅ Agent name was accepted");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify agent name acceptance: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify special characters not allowed
//	 */
//	@Then("it should not allow the special characters and shows error message as {string}")
//	public void itShouldNotAllowTheSpecialCharactersAndShowsErrorMessageAs(String errorMessage) {
//		try {
//			// Wait for error message to appear
//			page.waitForSelector("[data-testid='error-message']", new WaitForSelectorOptions().setTimeout(3000));
//
//			String actualErrorMessage = agentPersonalityPage.getAgentNameErrorMessage();
//			Assert.assertTrue("Error message should contain: " + errorMessage,
//					actualErrorMessage.contains(errorMessage));
//			System.out.println("✅ Special characters not allowed, error message: \"" + errorMessage + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify special characters validation: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify spaces acceptance
//	 */
//	@Then("it should accept the spaces inbetween the character but only spaces should not accepted")
//	public void itShouldAcceptTheSpacesInbetweenTheCharacterButOnlySpacesShouldNotAccepted() {
//		try {
//			boolean isSpacesAccepted = agentPersonalityPage.areSpacesAccepted();
//			Assert.assertTrue("Spaces between characters should be accepted", isSpacesAccepted);
//			System.out.println("✅ Spaces between characters are accepted");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify spaces acceptance: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify message display
//	 */
//	@Then("it should show message as {string}")
//	public void itShouldShowMessageAs(String message) {
//		try {
//			String actualMessage = agentPersonalityPage.getAgentNameMessage();
//			Assert.assertTrue("Message should contain: " + message, actualMessage.contains(message));
//			System.out.println("✅ Message displayed: \"" + message + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify message display: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	// Behavior Options Steps
//
//	/**
//	 * Step to locate Behavior options
//	 */
//	@When("I locate the {string} options")
//	public void iLocateTheBehaviorOptions(String optionType) {
//		try {
//			if ("Behavior".equals(optionType)) {
//				agentPersonalityPage.locateBehaviorOptions();
//
//				// Wait for behavior options to load
//				page.waitForSelector("[data-testid='behavior-options']", new WaitForSelectorOptions().setTimeout(3000));
//				System.out.println("✅ Located Behavior options");
//			}
//		} catch (Exception e) {
//			System.err.println("❌ Failed to locate Behavior options: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify Behavior dropdown options availability
//	 */
//	@Then("Behavior dropdown options in Agent Personality Component should be available")
//	public void behaviorDropdownOptionsInAgentPersonalityComponentShouldBeAvailable() {
//		try {
//			boolean areBehaviorOptionsAvailable = agentPersonalityPage.areBehaviorOptionsAvailable();
//			Assert.assertTrue("Behavior dropdown options should be available", areBehaviorOptionsAvailable);
//			System.out.println("✅ Behavior dropdown options are available");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify Behavior options availability: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify dropdown display
//	 */
//	@Then("dropdown should display as {string}")
//	public void dropdownShouldDisplayAs(String expectedOption) {
//		try {
//			List<String> actualOptions = agentPersonalityPage.getBehaviorOptions();
//			Assert.assertTrue("Dropdown should contain: " + expectedOption, actualOptions.contains(expectedOption));
//			System.out.println("✅ Behavior dropdown displays: \"" + expectedOption + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify dropdown display: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	// Language Style Steps
//
//	/**
//	 * Step to locate Language Style options
//	 */
//	@When("I locate the {string} options")
//	public void iLocateTheLanguageStyleOptions(String optionType) {
//		try {
//			if ("Language Style".equals(optionType)) {
//				agentPersonalityPage.locateLanguageStyleOptions();
//
//				// Wait for language style options to load
//				page.waitForSelector("[data-testid='language-style-options']",
//						new WaitForSelectorOptions().setTimeout(3000));
//				System.out.println("✅ Located Language Style options");
//			}
//		} catch (Exception e) {
//			System.err.println("❌ Failed to locate Language Style options: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify Language Style dropdown visibility
//	 */
//	@Then("Language Style dropdown should be in Agent Personality Component")
//	public void languageStyleDropdownShouldBeInAgentPersonalityComponent() {
//		try {
//			boolean isLanguageStyleDropdownVisible = agentPersonalityPage.isLanguageStyleDropdownVisible();
//			Assert.assertTrue("Language Style dropdown should be visible", isLanguageStyleDropdownVisible);
//			System.out.println("✅ Language Style dropdown is visible");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify Language Style dropdown visibility: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify language style options availability
//	 */
//	@Then("language style options should be available- {string}")
//	public void languageStyleOptionsShouldBeAvailable(String languageStyle) {
//		try {
//			List<String> availableOptions = agentPersonalityPage.getLanguageStyleOptions();
//			Assert.assertTrue("Language style option should be available: " + languageStyle,
//					availableOptions.contains(languageStyle));
//			System.out.println("✅ Language style option available: \"" + languageStyle + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify language style options: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify language style description
//	 */
//	@Then("it should be marked as {string}")
//	public void itShouldBeMarkedAs(String description) {
//		try {
//			String actualDescription = agentPersonalityPage.getLanguageStyleDescription();
//			Assert.assertTrue("Language style should be marked as: " + description,
//					actualDescription.contains(description));
//			System.out.println("✅ Language style marked as: \"" + description + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify language style description: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify language style tone
//	 */
//	@Then("the tone should be {string}")
//	public void theToneShouldBe(String tone) {
//		try {
//			String actualTone = agentPersonalityPage.getLanguageStyleTone();
//			Assert.assertTrue("Language style tone should be: " + tone, actualTone.contains(tone));
//			System.out.println("✅ Language style tone: \"" + tone + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify language style tone: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify default selection
//	 */
//	@Then("it should be the {string}")
//	public void itShouldBeThe(String selection) {
//		try {
//			boolean isDefaultSelection = agentPersonalityPage.isDefaultSelection(selection);
//			Assert.assertTrue("It should be the: " + selection, isDefaultSelection);
//			System.out.println("✅ It is the: \"" + selection + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify default selection: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	// Additional Helper Steps for Complex Scenarios
//
//	/**
//	 * Step to select behavior option
//	 */
//	@When("I select behavior option {string}")
//	public void iSelectBehaviorOption(String behaviorOption) {
//		try {
//			agentPersonalityPage.selectBehaviorOption(behaviorOption);
//
//			// Wait for selection to be processed
//			page.waitForTimeout(1000);
//			System.out.println("✅ Selected behavior option: \"" + behaviorOption + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to select behavior option: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to select language style
//	 */
//	@When("I select language style {string}")
//	public void iSelectLanguageStyle(String languageStyle) {
//		try {
//			agentPersonalityPage.selectLanguageStyle(languageStyle);
//
//			// Wait for selection to be processed
//			page.waitForTimeout(1000);
//			System.out.println("✅ Selected language style: \"" + languageStyle + "\"");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to select language style: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify all behavior options
//	 */
//	@Then("I should see all behavior options in the dropdown")
//	public void iShouldSeeAllBehaviorOptionsInTheDropdown() {
//		try {
//			List<String> expectedOptions = Arrays.asList("Empathetic and Supportive (For Support use case)",
//					"Respectful and Persuasive (For Sales use case)", "Clever and Playful (For Marketing use case)",
//					"Professional & Positive (Default)");
//
//			List<String> actualOptions = agentPersonalityPage.getBehaviorOptions();
//
//			for (String option : expectedOptions) {
//				Assert.assertTrue("Behavior option should be available: " + option, actualOptions.contains(option));
//				System.out.println("✅ Behavior option available: \"" + option + "\"");
//			}
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify all behavior options: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify all language style options
//	 */
//	@Then("I should see all language style options in the dropdown")
//	public void iShouldSeeAllLanguageStyleOptionsInTheDropdown() {
//		try {
//			List<String> expectedOptions = Arrays.asList("Straightforward", "Sophisticated", "Technical");
//
//			List<String> actualOptions = agentPersonalityPage.getLanguageStyleOptions();
//
//			for (String option : expectedOptions) {
//				Assert.assertTrue("Language style option should be available: " + option,
//						actualOptions.contains(option));
//				System.out.println("✅ Language style option available: \"" + option + "\"");
//			}
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify all language style options: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	// Validation Helper Steps
//
//	/**
//	 * Step to verify agent name validation rules
//	 */
//	@Then("the agent name field should have proper validation rules")
//	public void theAgentNameFieldShouldHaveProperValidationRules() {
//		try {
//			Map<String, Object> validationRules = agentPersonalityPage.getAgentNameValidationRules();
//			Assert.assertEquals("Minimum length should be 3", 3, validationRules.get("minLength"));
//			Assert.assertEquals("Maximum length should be 50", 50, validationRules.get("maxLength"));
//			Assert.assertFalse("Special characters should not be allowed",
//					(Boolean) validationRules.get("allowSpecialChars"));
//			Assert.assertTrue("Spaces should be allowed", (Boolean) validationRules.get("allowSpaces"));
//			System.out.println("✅ Agent name field has proper validation rules");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify agent name validation rules: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify behavior dropdown options
//	 */
//	@Then("the behavior dropdown should have all required options")
//	public void theBehaviorDropdownShouldHaveAllRequiredOptions() {
//		try {
//			List<String> behaviorOptions = agentPersonalityPage.getBehaviorOptions();
//			Assert.assertTrue("Behavior dropdown should have at least 4 options", behaviorOptions.size() >= 4);
//			System.out.println("✅ Behavior dropdown has all required options");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify behavior dropdown options: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify language style dropdown options
//	 */
//	@Then("the language style dropdown should have all required options")
//	public void theLanguageStyleDropdownShouldHaveAllRequiredOptions() {
//		try {
//			List<String> languageStyleOptions = agentPersonalityPage.getLanguageStyleOptions();
//			Assert.assertTrue("Language style dropdown should have at least 3 options",
//					languageStyleOptions.size() >= 3);
//			System.out.println("✅ Language style dropdown has all required options");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify language style dropdown options: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	// Error Handling Steps
//
//	/**
//	 * Step to verify error messages for invalid inputs
//	 */
//	@Then("I should see appropriate error messages for invalid inputs")
//	public void iShouldSeeAppropriateErrorMessagesForInvalidInputs() {
//		try {
//			List<String> errorMessages = agentPersonalityPage.getAllErrorMessages();
//			Assert.assertFalse("Error messages should not be empty", errorMessages.isEmpty());
//			System.out.println("✅ Appropriate error messages displayed for invalid inputs");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify error messages: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify form submission with invalid data
//	 */
//	@Then("the form should not submit with invalid data")
//	public void theFormShouldNotSubmitWithInvalidData() {
//		try {
//			boolean canSubmit = agentPersonalityPage.canSubmitForm();
//			Assert.assertFalse("Form should not submit with invalid data", canSubmit);
//			System.out.println("✅ Form does not submit with invalid data");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify form submission with invalid data: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	// Success Validation Steps
//
//	/**
//	 * Step to verify form submission with valid data
//	 */
//	@Then("the form should submit successfully with valid data")
//	public void theFormShouldSubmitSuccessfullyWithValidData() {
//		try {
//			boolean canSubmit = agentPersonalityPage.canSubmitForm();
//			Assert.assertTrue("Form should submit successfully with valid data", canSubmit);
//			System.out.println("✅ Form can submit successfully with valid data");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify form submission with valid data: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Step to verify success message
//	 */
//	@Then("I should see a success message after saving")
//	public void iShouldSeeASuccessMessageAfterSaving() {
//		try {
//			// Wait for success message to appear
//			page.waitForSelector("[data-testid='success-message']", new WaitForSelectorOptions().setTimeout(5000));
//
//			String successMessage = agentPersonalityPage.getSuccessMessage();
//			Assert.assertFalse("Success message should not be empty", successMessage.isEmpty());
//			System.out.println("✅ Success message displayed after saving");
//		} catch (Exception e) {
//			System.err.println("❌ Failed to verify success message: " + e.getMessage());
//			throw e;
//		}
//	}
//
//	/**
//	 * Cleanup method to close Playwright resources
//	 */
//	public void cleanup() {
//		try {
//			if (context != null) {
//				context.close();
//			}
//			if (browser != null) {
//				browser.close();
//			}
//			if (playwright != null) {
//				playwright.close();
//			}
//		} catch (Exception e) {
//			System.err.println("❌ Error during cleanup: " + e.getMessage());
//		}
//	}
//}