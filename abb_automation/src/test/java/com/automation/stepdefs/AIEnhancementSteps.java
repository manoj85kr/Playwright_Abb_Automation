package com.automation.stepdefs;

import org.testng.Assert;
import com.automation.pages.AIEnhancementPage;
import com.automation.pages.TestContext;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

/**
 * Step definitions for AI Enhancement functionality
 */
public class AIEnhancementSteps {

    private AIEnhancementPage aiEnhancementPage;
    private TestContext testContext;

    public AIEnhancementSteps(TestContext testContext) {
        this.testContext = testContext;
        this.aiEnhancementPage = new AIEnhancementPage(testContext.getPage(), testContext);
    }

    @And("the user clicks on Enhance with AI button")
    public void the_user_clicks_on_enhance_with_ai_button() throws Exception {
        boolean result = aiEnhancementPage.clickEnhanceWithAIButton();
        Assert.assertTrue(result, "Failed to click on Enhance with AI button");
    }

    @And("the user able to view the success message as {string}")
    public void the_user_able_to_view_the_success_message_as(String expectedMessage) throws Exception {
        boolean result = aiEnhancementPage.verifySuccessMessage(expectedMessage);
        Assert.assertTrue(result, "Failed to verify success message: " + expectedMessage);
    }

    @And("the user able to view the {string} header in the prompt")
    public void the_user_able_to_view_the_header_in_the_prompt(String expectedHeader) throws Exception {
        boolean result = aiEnhancementPage.verifyPromptHeader(expectedHeader);
        Assert.assertTrue(result, "Failed to verify prompt header: " + expectedHeader);
    }

    @And("the user clicks on the insert button")
    public void the_user_clicks_on_the_insert_button() throws Exception {
        boolean result = aiEnhancementPage.clickInsertButton();
        Assert.assertTrue(result, "Failed to click on insert button");
    }
} 