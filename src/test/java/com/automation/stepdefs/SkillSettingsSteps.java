package com.automation.stepdefs;

import com.automation.pages.LoginPage;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.AIAgentsPage;
import com.automation.pages.SkillSettingsPage;
import com.automation.pages.TestContext;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertEquals;

import java.io.IOException;
import org.apache.batik.transcoder.TranscoderException;
import com.aspose.ocr.AsposeOCRException;

public class SkillSettingsSteps {
    private static final Logger logger = LoggerFactory.getLogger(SkillSettingsSteps.class);
    private final LoginPage loginPage;
    private final GenericWorkspacePage workspacePage;
    private final AIAgentsPage aiAgentsPage;
    private final SkillSettingsPage skillSettingsPage;

    public SkillSettingsSteps(TestContext context) {
        Page page = context.getPage();
        this.loginPage = new LoginPage(page);
        this.workspacePage = new GenericWorkspacePage(page, context);
        this.aiAgentsPage = new AIAgentsPage(page);
        this.skillSettingsPage = new SkillSettingsPage(page);
    }

    @Given("the user is logged in to the Admin Console")
    public void userIsLoggedInToAdminConsole() throws IOException, TranscoderException, AsposeOCRException, InterruptedException {
        logger.info("==> STEP: the user is logged in to the Admin Console");
        // TODO: Replace with config-driven credentials if needed
        loginPage.login("admin", "password");
        logger.info("<== STEP: the user is logged in to the Admin Console");
    }

    @When("the user navigates to the AI admin section")
    public void theUserNavigatesToTheAIAdminSection() throws InterruptedException, IOException {
        logger.info("==> STEP: the user navigates to the AI admin section");
        // workspacePage.navigateToAIAdminSection(); // Not implemented yet
        logger.info("<== STEP: the user navigates to the AI admin section");
    }

//    @And("the user clicks on the {string} button")
//    public void theUserClicksOnButton(String buttonName) throws InterruptedException, IOException {
//        logger.info("==> STEP: the user clicks on the '{}' button", buttonName);
//        aiAgentsPage.clickButton(buttonName);
//        logger.info("<== STEP: the user clicks on the '{}' button", buttonName);
//    }

    @And("the user navigates to the {string} tab")
    public void theUserNavigatesToTab(String tabName) throws InterruptedException, IOException {
        logger.info("==> STEP: the user navigates to the '{}' tab", tabName);
        aiAgentsPage.navigateToTab(tabName);
        logger.info("<== STEP: the user navigates to the '{}' tab", tabName);
    }

    @And("the user enters a workspace name and creates the workspace")
    public void theUserEntersWorkspaceNameAndCreatesWorkspace() throws InterruptedException, IOException {
        logger.info("==> STEP: the user enters a workspace name and creates the workspace");
        workspacePage.userCreatesWorkspace();
        logger.info("<== STEP: the user enters a workspace name and creates the workspace");
    }

    @And("the user creates content in the workspace")
    public void theUserCreatesContentInTheWorkspace() throws InterruptedException, IOException {
        logger.info("==> STEP: the user creates content in the workspace");
        workspacePage.To_verify_user_able_view_and_click_on_Content_tab();
        logger.info("<== STEP: the user creates content in the workspace");
    }

    @And("the user creates a skill by providing required information")
    public void theUserCreatesASkill() throws InterruptedException, IOException {
        logger.info("==> STEP: the user creates a skill by providing required information");
        aiAgentsPage.enterSkillDetails();
        logger.info("<== STEP: the user creates a skill by providing required information");
    }

    @And("the user clicks on the settings icon for the skill")
    public void theUserClicksOnSettingsIconForTheSkill() throws InterruptedException, IOException {
        logger.info("==> STEP: the user clicks on the settings icon for the skill");
        skillSettingsPage.clickSettingsIcon();
        logger.info("<== STEP: the user clicks on the settings icon for the skill");
    }

    @Then("the settings side panel should appear")
    public void theSettingsSidePanelShouldAppear() throws InterruptedException, IOException {
        logger.info("==> STEP: the settings side panel should appear");
        skillSettingsPage.verifySettingsPanelVisible();
        logger.info("<== STEP: the settings side panel should appear");
    }

    @And("the {string} label and toggle should be visible in the side panel")
    public void theLabelAndToggleShouldBeVisibleInSidePanel(String label) throws InterruptedException, IOException {
        logger.info("==> STEP: the '{}' label and toggle should be visible in the side panel", label);
        skillSettingsPage.verifyLabelAndToggleVisible(label);
        logger.info("<== STEP: the '{}' label and toggle should be visible in the side panel", label);
    }

    @And("the skill should inherit agent-level settings by default")
    public void theSkillShouldInheritAgentLevelSettingsByDefault() throws InterruptedException, IOException {
        logger.info("==> STEP: the skill should inherit agent-level settings by default");
        skillSettingsPage.verifyInheritSettingsDefault();
        logger.info("<== STEP: the skill should inherit agent-level settings by default");
    }

    @And("the {string} toggle should be enabled and turned ON")
    public void theToggleShouldBeEnabledAndTurnedOn(String toggleLabel) throws InterruptedException, IOException {
        logger.info("==> STEP: the '{}' toggle should be enabled and turned ON", toggleLabel);
        skillSettingsPage.verifyToggleEnabledAndOn(toggleLabel);
        logger.info("<== STEP: the '{}' toggle should be enabled and turned ON", toggleLabel);
    }

    @Then("the created skill should be displayed in the listing page")
    public void theCreatedSkillShouldBeDisplayedInTheListingPage() throws InterruptedException, IOException {
        logger.info("==> STEP: the created skill should be displayed in the listing page");
        aiAgentsPage.verifySkillDisplayed();
        logger.info("<== STEP: the created skill should be displayed in the listing page");
    }

    @And("the created skill should display a settings icon in the listing page")
    public void theCreatedSkillShouldDisplaySettingsIcon() throws InterruptedException, IOException {
        logger.info("==> STEP: the created skill should display a settings icon in the listing page");
        aiAgentsPage.verifySettingsIconDisplayed();
        logger.info("<== STEP: the created skill should display a settings icon in the listing page");
    }

    // ... Add more step definitions as needed, following the BDD pattern ...
} 