package com.automation.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Page object for the Commerce Workspace page using Playwright.
 * This class handles all interactions with the workspace page.
 */
public class CommerceWorkspacePage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(CommerceWorkspacePage.class);
    
    /**
     * Constructor for the CommerceWorkspacePage.
     * 
     * @param page The Playwright Page instance
     */
    public CommerceWorkspacePage(Page page) {
        super(page);
        logger.info("CommerceWorkspacePage initialized with Page instance");
    }
    
    /**
     * Navigates to the workspace page.
     */
    public void navigateToWorkspacePage() {
        logger.info("Navigating to workspace page");
        try {
            // Navigate to workspace URL or click on workspace menu
            page.locator("//div[contains(text(),'Workspace')]").click();
            page.waitForLoadState();
            logger.info("Successfully navigated to workspace page");
        } catch (Exception e) {
            logger.error("Failed to navigate to workspace page: {}", e.getMessage());
            throw new RuntimeException("Failed to navigate to workspace page", e);
        }
    }
    
    /**
     * Creates a new workspace.
     */
    public void createNewWorkspace() {
        logger.info("Creating new workspace");
        try {
            page.locator("//button[contains(text(),'Create Workspace')]").click();
            page.waitForLoadState();
            logger.info("Create workspace button clicked");
        } catch (Exception e) {
            logger.error("Failed to create new workspace: {}", e.getMessage());
            throw new RuntimeException("Failed to create new workspace", e);
        }
    }
    
    /**
     * Enters workspace name.
     * 
     * @param workspaceName The name of the workspace
     */
    public void enterWorkspaceName(String workspaceName) {
        logger.info("Entering workspace name: {}", workspaceName);
        try {
            page.locator("//input[@placeholder='Enter workspace name']").fill(workspaceName);
            logger.info("Workspace name entered successfully");
        } catch (Exception e) {
            logger.error("Failed to enter workspace name: {}", e.getMessage());
            throw new RuntimeException("Failed to enter workspace name", e);
        }
    }
    
    /**
     * Selects workspace type.
     * 
     * @param workspaceType The type of workspace to select
     */
    public void selectWorkspaceType(String workspaceType) {
        logger.info("Selecting workspace type: {}", workspaceType);
        try {
            page.locator("//div[contains(text(),'" + workspaceType + "')]").click();
            logger.info("Workspace type selected successfully");
        } catch (Exception e) {
            logger.error("Failed to select workspace type: {}", e.getMessage());
            throw new RuntimeException("Failed to select workspace type", e);
        }
    }
    
    /**
     * Clicks on create workspace button.
     */
    public void clickCreateWorkspaceButton() {
        logger.info("Clicking create workspace button");
        try {
            page.locator("//button[contains(text(),'Create')]").click();
            page.waitForLoadState();
            logger.info("Create workspace button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click create workspace button: {}", e.getMessage());
            throw new RuntimeException("Failed to click create workspace button", e);
        }
    }
    
    /**
     * Checks if workspace was created successfully.
     * 
     * @return true if workspace was created, false otherwise
     */
    public boolean isWorkspaceCreated() {
        try {
            return page.locator("//div[contains(text(),'created successfully')]").isVisible();
        } catch (Exception e) {
            logger.error("Failed to check if workspace was created: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Searches for a workspace.
     * 
     * @param workspaceName The name of the workspace to search for
     */
    public void searchWorkspace(String workspaceName) {
        logger.info("Searching for workspace: {}", workspaceName);
        try {
            page.locator("//input[@placeholder='Search workspaces']").fill(workspaceName);
            logger.info("Workspace search completed");
        } catch (Exception e) {
            logger.error("Failed to search workspace: {}", e.getMessage());
            throw new RuntimeException("Failed to search workspace", e);
        }
    }
    
    /**
     * Checks if workspace was found in search results.
     * 
     * @return true if workspace was found, false otherwise
     */
    public boolean isWorkspaceFound() {
        try {
            return page.locator("//div[contains(text(),'workspace')]").isVisible();
        } catch (Exception e) {
            logger.error("Failed to check if workspace was found: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Deletes the workspace.
     */
    public void deleteWorkspace() {
        logger.info("Deleting workspace");
        try {
            page.locator("//button[contains(text(),'Delete')]").click();
            page.locator("//button[contains(text(),'Confirm')]").click();
            page.waitForLoadState();
            logger.info("Workspace deleted successfully");
        } catch (Exception e) {
            logger.error("Failed to delete workspace: {}", e.getMessage());
            throw new RuntimeException("Failed to delete workspace", e);
        }
    }
    
    /**
     * Checks if workspace was deleted successfully.
     * 
     * @return true if workspace was deleted, false otherwise
     */
    public boolean isWorkspaceDeleted() {
        try {
            return page.locator("//div[contains(text(),'deleted successfully')]").isVisible();
        } catch (Exception e) {
            logger.error("Failed to check if workspace was deleted: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Edits the workspace.
     */
    public void editWorkspace() {
        logger.info("Editing workspace");
        try {
            page.locator("//button[contains(text(),'Edit')]").click();
            logger.info("Edit workspace button clicked");
        } catch (Exception e) {
            logger.error("Failed to edit workspace: {}", e.getMessage());
            throw new RuntimeException("Failed to edit workspace", e);
        }
    }
    
    /**
     * Updates workspace name.
     * 
     * @param newWorkspaceName The new name for the workspace
     */
    public void updateWorkspaceName(String newWorkspaceName) {
        logger.info("Updating workspace name to: {}", newWorkspaceName);
        try {
            page.locator("//input[@placeholder='Enter workspace name']").fill(newWorkspaceName);
            logger.info("Workspace name updated successfully");
        } catch (Exception e) {
            logger.error("Failed to update workspace name: {}", e.getMessage());
            throw new RuntimeException("Failed to update workspace name", e);
        }
    }
    
    /**
     * Checks if workspace was updated successfully.
     * 
     * @return true if workspace was updated, false otherwise
     */
    public boolean isWorkspaceUpdated() {
        try {
            return page.locator("//div[contains(text(),'updated successfully')]").isVisible();
        } catch (Exception e) {
            logger.error("Failed to check if workspace was updated: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Navigates to workspace settings.
     */
    public void navigateToSettings() {
        logger.info("Navigating to workspace settings");
        try {
            page.locator("//a[contains(text(),'Settings')]").click();
            page.waitForLoadState();
            logger.info("Navigated to workspace settings");
        } catch (Exception e) {
            logger.error("Failed to navigate to workspace settings: {}", e.getMessage());
            throw new RuntimeException("Failed to navigate to workspace settings", e);
        }
    }
    
    /**
     * Checks if settings page is displayed.
     * 
     * @return true if settings page is displayed, false otherwise
     */
    public boolean isSettingsPageDisplayed() {
        try {
            return page.locator("//h1[contains(text(),'Settings')]").isVisible();
        } catch (Exception e) {
            logger.error("Failed to check if settings page is displayed: {}", e.getMessage());
            return false;
        }
    }
} 