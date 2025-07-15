package com.automation.stepdefs;

import org.testng.Assert;
import com.automation.pages.LoginPage;
import com.automation.pages.TestContext;
import com.automation.utils.ExtentReportManager;
import com.automation.utils.BrowserManager;
import com.microsoft.playwright.Page;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Step definitions for logout functionality
 */
public class LogoutSteps {

    private final LoginPage loginPage;
    private final TestContext testContext;
    private Scenario scenario;
    private Page page;

    /**
     * Constructor for dependency injection. PicoContainer will inject the
     * TestContext instance.
     * 
     * @param testContext The test context containing the Page instance
     */
    public LogoutSteps(TestContext testContext) {
        this.testContext = testContext;
        this.loginPage = new LoginPage(testContext.getPage());
        this.page = testContext.getPage();
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    /**
     * Step definition for user logout functionality
     * Then the user should be able to logout the application
     */
    @Then("the user should be able to logout the application")
    public void the_user_should_be_able_to_logout_the_application() {
        try {
            ExtentReportManager.logInfo("User logout from application");
            
            // Perform logout
            loginPage.logout();
            
            // Verify logout was successful
            boolean isLoggedOut = loginPage.isLoginPageDisplayed();
            Assert.assertTrue(isLoggedOut, "User should be logged out and login page should be displayed");
            
            // Close browser after logout
            BrowserManager.closeBrowser();
            ExtentReportManager.logInfo("Browser closed after logout");
            
            ExtentReportManager.logPass("User successfully logged out from application");
            
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to logout from application: " + e.getMessage());
            throw new RuntimeException("Logout failed", e);
        }
    }

    /**
     * Step definition for verifying logout functionality
     * Then the user should be logged out successfully
     */
    @Then("the user should be logged out successfully")
    public void the_user_should_be_logged_out_successfully() {
        try {
            ExtentReportManager.logInfo("Verify user logout success");
            
            // Verify login page is displayed
            boolean isLoginPageDisplayed = loginPage.isLoginPageDisplayed();
            Assert.assertTrue(isLoginPageDisplayed, "Login page should be displayed after logout");
            
            // Verify user is not on dashboard
            boolean isOnDashboard = page.locator("//div[@id='dashboard']").isVisible();
            Assert.assertFalse(isOnDashboard, "User should not be on dashboard after logout");
            
            // Close browser after logout verification
            BrowserManager.closeBrowser();
            ExtentReportManager.logInfo("Browser closed after logout verification");
            
            ExtentReportManager.logPass("User logout verification successful");
            
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to verify logout: " + e.getMessage());
            throw new RuntimeException("Logout verification failed", e);
        }
    }

    /**
     * Step definition for user performing logout action
     * When the user performs logout action
     */
    @When("the user performs logout action")
    public void the_user_performs_logout_action() {
        try {
            ExtentReportManager.logInfo("User performing logout action");
            
            // Perform logout
            loginPage.logout();
            
            // Close browser after logout action
            BrowserManager.closeBrowser();
            ExtentReportManager.logInfo("Browser closed after logout action");
            
            ExtentReportManager.logPass("User performed logout action successfully");
            
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to perform logout action: " + e.getMessage());
            throw new RuntimeException("Logout action failed", e);
        }
    }

    /**
     * Step definition for user clicking logout button
     * When the user clicks on logout button
     */
    @When("the user clicks on logout button")
    public void the_user_clicks_on_logout_button() {
        try {
            ExtentReportManager.logInfo("User clicking logout button");
            
            // Click on user avatar
            page.locator(com.automation.locators.Login.logout_Avatar).click();
            
            // Click on logout menu item
            page.locator(com.automation.locators.Login.logout_Menu).click();
            
            // Close browser after logout button click
            BrowserManager.closeBrowser();
            ExtentReportManager.logInfo("Browser closed after logout button click");
            
            ExtentReportManager.logPass("User clicked logout button successfully");
            
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to click logout button: " + e.getMessage());
            throw new RuntimeException("Logout button click failed", e);
        }
    }

    /**
     * Step definition for verifying login page is displayed
     * And the login page should be displayed
     */
    @And("the login page should be displayed")
    public void the_login_page_should_be_displayed() {
        try {
            ExtentReportManager.logInfo("Verifying login page is displayed");
            
            // Verify login page is displayed
            boolean isLoginPageDisplayed = loginPage.isLoginPageDisplayed();
            Assert.assertTrue(isLoginPageDisplayed, "Login page should be displayed");
            
            // Close browser after login page verification
            BrowserManager.closeBrowser();
            ExtentReportManager.logInfo("Browser closed after login page verification");
            
            ExtentReportManager.logPass("Login page is displayed successfully");
            
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to verify login page display: " + e.getMessage());
            throw new RuntimeException("Login page verification failed", e);
        }
    }
} 