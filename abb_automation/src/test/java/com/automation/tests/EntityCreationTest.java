package com.automation.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;

import com.automation.config.PlaywrightFactory;
import com.automation.pages.CreateEntitiesPagePlaywright;
import com.automation.pages.TestContext;
import com.automation.pages.LoginPage;
import com.automation.config.Configuration;
import com.automation.config.PageProvider;
import com.automation.pages.BasePage;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.microsoft.playwright.Page;

public class EntityCreationTest {

    private Page page;
    private CreateEntitiesPagePlaywright entitiesPage;
    private TestContext testContext;
    private BasePage basePage;
    private String workspaceName;
    private String intentName;

    @BeforeMethod
    public void setUp() throws Exception {
        PageProvider pageProvider = new PageProvider();
        page = pageProvider.get();
        testContext = TestContext.createInstance(pageProvider);
        entitiesPage = new CreateEntitiesPagePlaywright(page);
        basePage = new BasePage(page);

        // --- COMPLETE WORKFLOW SETUP ---
        
        // Step 1: Login
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLoginPage();
        loginPage.login(
            Configuration.getInstance().getProperty("userName"),
            Configuration.getInstance().getProperty("passWord")
        );

        // Step 2: Create Workspace
        workspaceName = basePage.workspaceCreation();
        Assert.assertNotNull(workspaceName, "Workspace creation failed");
        System.out.println("Created workspace: " + workspaceName);

        // Step 3: Create Intent
        intentName = Console_Intent_Entities_Config_Values.ValidEMIIntentName;
        boolean intentCreated = createIntent(intentName, 
            Console_Intent_Entities_Config_Values.ValidEMIIntentDescription);
        Assert.assertTrue(intentCreated, "Intent creation failed");
        System.out.println("Created intent: " + intentName);
    }

    private boolean createIntent(String intentName, String intentDescription) {
        try {
            // Navigate to Intents tab using tabSelection method
            String intentsTabLocator = basePage.tabSelection("Intents");
            page.waitForSelector(intentsTabLocator, new Page.WaitForSelectorOptions().setTimeout(10000));
            page.click(intentsTabLocator);
            
            // Wait for the Intents page to load completely
            page.waitForTimeout(2000);
            
            // Wait for and click Create Intent button using the correct locator
            if (!basePage.waitForAndClick(Create_Intent_Locators.intentCreateButton)) {
                System.err.println("Failed to click Create Intent button");
                return false;
            }

            // Wait for the intent form to load
            page.waitForTimeout(1000);

            // Enter intent details
            if (!basePage.enterIntentDetails(page, intentName, intentDescription)) {
                System.err.println("Failed to enter intent details");
                return false;
            }

            // Generate utterances
            if (!basePage.utterancesGenerationMethod()) {
                System.err.println("Failed to generate utterances");
                return false;
            }

            // Add manual utterances
            String[] utterances = Console_Intent_Entities_Config_Values.IntentEMIManual20Utterances.split(";");
            for (String utterance : utterances) {
                if (!basePage.waitForAndEnterText(Create_Intent_Locators.intentAddUtterance, utterance.trim())) {
                    System.err.println("Failed to enter utterance: " + utterance);
                    return false;
                }
                if (!basePage.clickIfVisible(Create_Intent_Locators.intentAddButton)) {
                    System.err.println("Failed to click Add button for utterance: " + utterance);
                    return false;
                }
                page.waitForTimeout(500); // Small delay between utterances
            }

            // Save intent using the correct locator
            if (!basePage.clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)) {
                System.err.println("Failed to click Save & Train button");
                return false;
            }

            // Wait for success message
            page.waitForTimeout(2000);
            if (basePage.isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptText)) {
                System.out.println("Intent created successfully");
                return true;
            } else {
                System.err.println("Success message not found after intent creation");
                return false;
            }
            
        } catch (Exception e) {
            System.err.println("Error creating intent: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @AfterMethod
    public void tearDown() {
        if (page != null) {
            page.close();
        }
    }

    @Test(description = "Test basic entity creation workflow")
    public void testBasicEntityCreation() {
        try {
            // Generate unique entity name
            String entityName = entitiesPage.generateRandomEntityName();
            String entityDescription = "Test entity description for automation testing";
            String entityType = "Local";
            String mappedIntent = intentName; // Use the created intent

            // Create entity
            boolean result = entitiesPage.createEntity(entityName, entityDescription, entityType, mappedIntent, null, null);
            
            Assert.assertTrue(result, "Entity creation should be successful");
            
            // Validate creation
            boolean validationResult = entitiesPage.validateEntityCreationSuccess();
            Assert.assertTrue(validationResult, "Entity creation validation should pass");
            
        } catch (Exception e) {
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }

    @Test(description = "Test entity creation with additional parameters")
    public void testEntityCreationWithAdditionalParameters() {
        try {
            // Generate unique entity name
            String entityName = entitiesPage.generateRandomEntityName();
            String entityDescription = "Test entity with additional parameters";
            String entityType = "Local";
            String mappedIntent = intentName; // Use the created intent

            // Create entity with additional parameters
            boolean result = entitiesPage.createEntityWithAdditionalParameters(
                entityName, entityDescription, entityType, mappedIntent, 
                java.util.Arrays.asList("Sample1", "Sample2", "Sample3")
            );
            
            Assert.assertTrue(result, "Entity creation with additional parameters should be successful");
            
        } catch (Exception e) {
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }

    @Test(description = "Test complete entity creation workflow")
    public void testCompleteEntityCreationWorkflow() {
        try {
            // Generate unique entity name
            String entityName = entitiesPage.generateRandomEntityName();
            String entityDescription = "Complete workflow test entity";
            String entityType = "Local";
            String mappedIntent = intentName; // Use the created intent

            // Execute complete workflow
            boolean result = entitiesPage.completeEntityCreationWorkflow(
                entityName, entityDescription, entityType, mappedIntent
            );
            
            Assert.assertTrue(result, "Complete entity creation workflow should be successful");
            
        } catch (Exception e) {
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }

    @Test(description = "Test entity search functionality")
    public void testEntitySearch() {
        try {
            // Generate unique entity name
            String entityName = entitiesPage.generateRandomEntityName();
            String entityDescription = "Search test entity";
            String entityType = "Local";
            String mappedIntent = intentName; // Use the created intent

            // Create entity first
            boolean createResult = entitiesPage.createEntity(entityName, entityDescription, entityType, mappedIntent, null, null);
            Assert.assertTrue(createResult, "Entity should be created successfully for search test");

            // Test search functionality
            boolean searchResult = entitiesPage.searchEntity(entityName);
            Assert.assertTrue(searchResult, "Entity should be found in search");
            
        } catch (Exception e) {
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
} 