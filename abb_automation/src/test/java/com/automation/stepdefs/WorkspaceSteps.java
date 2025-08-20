package com.automation.stepdefs;

import com.automation.config.PlaywrightFactory;
import com.automation.pages.CommerceWorkspacePage;
import com.automation.pages.TestContext;
import com.automation.utils.CommonUiFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.testng.Assert;

public class WorkspaceSteps {
    
    private final PlaywrightFactory playwrightFactory;
    private final CommerceWorkspacePage workspacePage;
    private final CommonUiFunctions commonUiFunctions;
    private final TestContext testContext;
    
    public WorkspaceSteps(PlaywrightFactory playwrightFactory, TestContext testContext) {
        this.playwrightFactory = playwrightFactory;
        this.testContext = testContext;
        this.workspacePage = new CommerceWorkspacePage(playwrightFactory.initializePage("chromium", false), testContext);
        this.commonUiFunctions = new CommonUiFunctions(playwrightFactory.initializePage("chromium", false));
    }
    
    @Given("I am on the workspace page")
    public void iAmOnTheWorkspacePage() {
        workspacePage.navigateToWorkspacePage();
    }
    
    @When("I create a new workspace")
    public void iCreateANewWorkspace() {
        workspacePage.createNewWorkspace();
    }
    
    @And("I enter workspace name {string}")
    public void iEnterWorkspaceName(String workspaceName) {
        workspacePage.enterWorkspaceName(workspaceName);
    }
    
    @And("I select workspace type {string}")
    public void iSelectWorkspaceType(String workspaceType) {
        workspacePage.selectWorkspaceType(workspaceType);
    }
    
    @And("I click on create workspace button")
    public void iClickOnCreateWorkspaceButton() {
        workspacePage.clickCreateWorkspaceButton();
    }
    
    @Then("I should see workspace created successfully")
    public void iShouldSeeWorkspaceCreatedSuccessfully() {
        Assert.assertTrue(workspacePage.isWorkspaceCreated(), "Workspace creation failed");
    }
    
    @When("I search for workspace {string}")
    public void iSearchForWorkspace(String workspaceName) {
        workspacePage.searchWorkspace(workspaceName);
    }
    
    @Then("I should see the workspace in search results")
    public void iShouldSeeTheWorkspaceInSearchResults() {
        Assert.assertTrue(workspacePage.isWorkspaceFound(), "Workspace not found in search results");
    }
    
    @When("I delete the workspace")
    public void iDeleteTheWorkspace() {
        workspacePage.deleteWorkspace();
    }
    
    @Then("I should see workspace deleted successfully")
    public void iShouldSeeWorkspaceDeletedSuccessfully() {
        Assert.assertTrue(workspacePage.isWorkspaceDeleted(), "Workspace deletion failed");
    }
    
    @When("I edit the workspace")
    public void iEditTheWorkspace() {
        workspacePage.editWorkspace();
    }
    
    @And("I update workspace name to {string}")
    public void iUpdateWorkspaceNameTo(String newWorkspaceName) {
        workspacePage.updateWorkspaceName(newWorkspaceName);
    }
    
    @Then("I should see workspace updated successfully")
    public void iShouldSeeWorkspaceUpdatedSuccessfully() {
        Assert.assertTrue(workspacePage.isWorkspaceUpdated(), "Workspace update failed");
    }
    
    @When("I navigate to workspace settings")
    public void iNavigateToWorkspaceSettings() {
        workspacePage.navigateToSettings();
    }
    
    @Then("I should see workspace settings page")
    public void iShouldSeeWorkspaceSettingsPage() {
        Assert.assertTrue(workspacePage.isSettingsPageDisplayed(), "Settings page not displayed");
    }
} 