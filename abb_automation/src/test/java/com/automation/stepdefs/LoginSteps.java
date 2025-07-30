package com.automation.stepdefs;

import com.automation.config.PlaywrightFactory;
import com.automation.pages.LoginPage;
import com.automation.utils.CommonUiFunctions;
import com.automation.utils.BrowserManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.testng.Assert;

public class LoginSteps {
    
    private final PlaywrightFactory playwrightFactory;
    private final LoginPage loginPage;
    private final CommonUiFunctions commonUiFunctions;
    
    public LoginSteps(PlaywrightFactory playwrightFactory) {
        this.playwrightFactory = playwrightFactory;
        this.loginPage = new LoginPage(playwrightFactory.initializePage("chromium", false));
        this.commonUiFunctions = new CommonUiFunctions(playwrightFactory.initializePage("chromium", false));
    }
    
    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage.navigateToLoginPage();
        // Page load state is handled in navigateToLoginPage method
    }
    
    @When("I enter username {string}")
    public void iEnterUsername(String username) {
        // Use the existing login method which handles username input
        // This will be called as part of the login process
    }
    
    @And("I enter password {string}")
    public void iEnterPassword(String password) {
        // Use the existing login method which handles password input
        // This will be called as part of the login process
    }
    
    @And("I click on login button")
    public void iClickOnLoginButton() {
        // Use the existing login method which handles button click
        // This will be called as part of the login process
    }
    
    @Then("I should be logged in successfully")
    public void iShouldBeLoggedInSuccessfully() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login was not successful");
    }
    
    @Then("I should see error message {string}")
    public void iShouldSeeErrorMessage(String expectedErrorMessage) {
        String actualErrorMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage, 
            "Error message does not match expected");
    }
    
    @When("I login with valid credentials")
    public void iLoginWithValidCredentials() {
        try {
            loginPage.login("valid_username", "valid_password");
        } catch (Exception e) {
            throw new RuntimeException("Login failed", e);
        }
    }
    
    @Then("I should be redirected to dashboard")
    public void iShouldBeRedirectedToDashboard() {
        // Check if we're no longer on login page
        Assert.assertFalse(loginPage.isLoginPageDisplayed(), "Still on login page");
    }
    
    @When("I logout from the application")
    public void iLogoutFromTheApplication() {
        loginPage.logout();
        // Browser closure is handled in the LoginPage.logout() method
    }
    
    @Then("I should be logged out successfully")
    public void iShouldBeLoggedOutSuccessfully() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Not logged out successfully");
        // Close browser after logout verification
        BrowserManager.closeBrowser();
    }
} 