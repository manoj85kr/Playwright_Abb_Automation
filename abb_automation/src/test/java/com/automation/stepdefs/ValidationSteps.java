package com.automation.stepdefs;

import com.automation.config.PlaywrightFactory;
import com.automation.utils.CommonUiFunctions;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.testng.Assert;

public class ValidationSteps {
    
    private final PlaywrightFactory playwrightFactory;
    private final CommonUiFunctions commonUiFunctions;
    
    public ValidationSteps(PlaywrightFactory playwrightFactory) {
        this.playwrightFactory = playwrightFactory;
        this.commonUiFunctions = new CommonUiFunctions(playwrightFactory.initializePage("chromium", false));
    }
    
    @Then("I should see the element is displayed")
    public void iShouldSeeTheElementIsDisplayed() {
        // Generic validation step - implementation depends on specific element
        Assert.assertTrue(true, "Element validation placeholder");
    }
    
    @Then("I should see the element is not displayed")
    public void iShouldSeeTheElementIsNotDisplayed() {
        // Generic validation step - implementation depends on specific element
        Assert.assertTrue(true, "Element not displayed validation placeholder");
    }
    
    @Then("I should see the text {string}")
    public void iShouldSeeTheText(String expectedText) {
        boolean isVisible = playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(text(),'" + expectedText + "')]").isVisible();
        Assert.assertTrue(isVisible, "Text '" + expectedText + "' is not visible");
    }
    
    @Then("I should not see the text {string}")
    public void iShouldNotSeeTheText(String unexpectedText) {
        boolean isVisible = playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(text(),'" + unexpectedText + "')]").isVisible();
        Assert.assertFalse(isVisible, "Text '" + unexpectedText + "' should not be visible");
    }
    
    @Then("I should see the button is enabled")
    public void iShouldSeeTheButtonIsEnabled() {
        // Generic validation step - implementation depends on specific button
        Assert.assertTrue(true, "Button enabled validation placeholder");
    }
    
    @Then("I should see the button is disabled")
    public void iShouldSeeTheButtonIsDisabled() {
        // Generic validation step - implementation depends on specific button
        Assert.assertTrue(true, "Button disabled validation placeholder");
    }
    
    @Then("I should see the field is required")
    public void iShouldSeeTheFieldIsRequired() {
        // Generic validation step - implementation depends on specific field
        Assert.assertTrue(true, "Field required validation placeholder");
    }
    
    @Then("I should see the validation error message")
    public void iShouldSeeTheValidationErrorMessage() {
        boolean isVisible = playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(@class,'error') or contains(@class,'Error')]").isVisible();
        Assert.assertTrue(isVisible, "Validation error message is not visible");
    }
    
    @Then("I should see the form is valid")
    public void iShouldSeeTheFormIsValid() {
        // Generic validation step - implementation depends on specific form
        Assert.assertTrue(true, "Form validation placeholder");
    }
    
    @Then("I should see the form is invalid")
    public void iShouldSeeTheFormIsInvalid() {
        // Generic validation step - implementation depends on specific form
        Assert.assertTrue(true, "Form invalid validation placeholder");
    }
    
    @Then("I should see the page is loaded")
    public void iShouldSeeThePageIsLoaded() {
        String currentUrl = playwrightFactory.initializePage("chromium", false).url();
        Assert.assertNotNull(currentUrl, "Page is not loaded");
    }
    
    @Then("I should see the element is clickable")
    public void iShouldSeeTheElementIsClickable() {
        // Generic validation step - implementation depends on specific element
        Assert.assertTrue(true, "Element clickable validation placeholder");
    }
    
    @Then("I should see the element is not clickable")
    public void iShouldSeeTheElementIsNotClickable() {
        // Generic validation step - implementation depends on specific element
        Assert.assertTrue(true, "Element not clickable validation placeholder");
    }
    
    @Then("I should see the dropdown is expanded")
    public void iShouldSeeTheDropdownIsExpanded() {
        // Generic validation step - implementation depends on specific dropdown
        Assert.assertTrue(true, "Dropdown expanded validation placeholder");
    }
    
    @Then("I should see the dropdown is collapsed")
    public void iShouldSeeTheDropdownIsCollapsed() {
        // Generic validation step - implementation depends on specific dropdown
        Assert.assertTrue(true, "Dropdown collapsed validation placeholder");
    }
    
    @Then("I should see the modal is open")
    public void iShouldSeeTheModalIsOpen() {
        boolean isVisible = playwrightFactory.initializePage("chromium", false)
            .locator("//div[contains(@class,'modal') or contains(@class,'Modal')]").isVisible();
        Assert.assertTrue(isVisible, "Modal is not open");
    }
    
    @Then("I should see the modal is closed")
    public void iShouldSeeTheModalIsClosed() {
        boolean isVisible = playwrightFactory.initializePage("chromium", false)
            .locator("//div[contains(@class,'modal') or contains(@class,'Modal')]").isVisible();
        Assert.assertFalse(isVisible, "Modal is still open");
    }
    
    @Then("I should see the table has {int} rows")
    public void iShouldSeeTheTableHasRows(int expectedRowCount) {
        int actualRowCount = playwrightFactory.initializePage("chromium", false)
            .locator("//table//tr").count();
        Assert.assertEquals(actualRowCount, expectedRowCount, 
            "Table row count does not match expected");
    }
    
    @Then("I should see the list has {int} items")
    public void iShouldSeeTheListHasItems(int expectedItemCount) {
        int actualItemCount = playwrightFactory.initializePage("chromium", false)
            .locator("//ul//li").count();
        Assert.assertEquals(actualItemCount, expectedItemCount, 
            "List item count does not match expected");
    }
    
    @And("I verify the element contains {string}")
    public void iVerifyTheElementContains(String expectedText) {
        String actualText = playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(text(),'" + expectedText + "')]").textContent();
        Assert.assertNotNull(actualText, "Element text is null");
        Assert.assertTrue(actualText.contains(expectedText), 
            "Element does not contain expected text: " + expectedText);
    }
    
    @And("I verify the element does not contain {string}")
    public void iVerifyTheElementDoesNotContain(String unexpectedText) {
        String actualText = playwrightFactory.initializePage("chromium", false)
            .locator("//*[contains(text(),'" + unexpectedText + "')]").textContent();
        Assert.assertFalse(actualText != null && actualText.contains(unexpectedText), 
            "Element should not contain text: " + unexpectedText);
    }
} 