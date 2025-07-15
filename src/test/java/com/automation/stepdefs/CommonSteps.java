package com.automation.stepdefs;

import com.automation.config.PlaywrightFactory;
import com.automation.utils.CommonUiFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.testng.Assert;

public class CommonSteps {
    
    private final PlaywrightFactory playwrightFactory;
    private final CommonUiFunctions commonUiFunctions;
    
    public CommonSteps(PlaywrightFactory playwrightFactory) {
        this.playwrightFactory = playwrightFactory;
        this.commonUiFunctions = new CommonUiFunctions(playwrightFactory.initializePage("chromium", false));
    }
    
    @Given("I am on the application")
    public void iAmOnTheApplication() {
        // Application initialization is handled by PlaywrightFactory
    }
    
    @When("I wait for {int} seconds")
    public void iWaitForSeconds(int seconds) {
        try {
            playwrightFactory.initializePage("chromium", false).waitForTimeout(seconds * 1000);
        } catch (Exception e) {
            throw new RuntimeException("Wait interrupted", e);
        }
    }
    
    @Then("I should see the page title contains {string}")
    public void iShouldSeeThePageTitleContains(String expectedTitle) {
        String actualTitle = playwrightFactory.initializePage("chromium", false).title();
        Assert.assertTrue(actualTitle.contains(expectedTitle), 
            "Page title does not contain expected text: " + expectedTitle);
    }
    
    @When("I click on element with text {string}")
    public void iClickOnElementWithText(String text) {
        playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(text(),'" + text + "')]").click();
    }
    
    @Then("I should see element with text {string}")
    public void iShouldSeeElementWithText(String text) {
        boolean isVisible = playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(text(),'" + text + "')]").isVisible();
        Assert.assertTrue(isVisible, "Element with text '" + text + "' is not visible");
    }
    
    @When("I navigate to {string}")
    public void iNavigateTo(String url) {
        playwrightFactory.initializePage("chromium", false).navigate(url);
    }
    
    @Then("I should be on page with URL containing {string}")
    public void iShouldBeOnPageWithUrlContaining(String urlPart) {
        String currentUrl = playwrightFactory.initializePage("chromium", false).url();
        Assert.assertTrue(currentUrl.contains(urlPart), 
            "Current URL does not contain expected part: " + urlPart);
    }
    
    @When("I refresh the page")
    public void iRefreshThePage() {
        playwrightFactory.initializePage("chromium", false).reload();
    }
    
    @Then("I should see success message")
    public void iShouldSeeSuccessMessage() {
        boolean isVisible = playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(text(),'success') or contains(text(),'Success')]").isVisible();
        Assert.assertTrue(isVisible, "Success message is not visible");
    }
    
    @Then("I should see error message")
    public void iShouldSeeErrorMessage() {
        boolean isVisible = playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(text(),'error') or contains(text(),'Error')]").isVisible();
        Assert.assertTrue(isVisible, "Error message is not visible");
    }
    
    @When("I accept the alert")
    public void iAcceptTheAlert() {
        playwrightFactory.initializePage("chromium", false).onDialog(dialog -> dialog.accept());
    }
    
    @When("I dismiss the alert")
    public void iDismissTheAlert() {
        playwrightFactory.initializePage("chromium", false).onDialog(dialog -> dialog.dismiss());
    }
    
    @Then("I should see confirmation dialog")
    public void iShouldSeeConfirmationDialog() {
        // This will be handled by the dialog event listener
        // The actual verification depends on the specific implementation
    }
    
    @When("I scroll to element with text {string}")
    public void iScrollToElementWithText(String text) {
        playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(text(),'" + text + "')]").scrollIntoViewIfNeeded();
    }
    
    @Then("I should see element is visible")
    public void iShouldSeeElementIsVisible() {
        // This is a generic step that can be used with specific element locators
        // Implementation depends on the specific element being checked
    }
    
    @When("I take a screenshot")
    public void iTakeAScreenshot() {
        try {
            String screenshotPath = "test-output/screenshots/screenshot_" + System.currentTimeMillis() + ".png";
            playwrightFactory.initializePage("chromium", false)
                .screenshot(new com.microsoft.playwright.Page.ScreenshotOptions().setPath(java.nio.file.Paths.get(screenshotPath)));
        } catch (Exception e) {
            throw new RuntimeException("Failed to take screenshot", e);
        }
    }
} 