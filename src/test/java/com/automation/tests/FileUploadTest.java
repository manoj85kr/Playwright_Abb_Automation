package com.automation.tests;

import com.automation.config.PageProvider;
import com.automation.pages.GenericWorkspacePage;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.automation.pages.LoginPage;
import com.automation.config.Configuration;

public class FileUploadTest {
    
    private Page page;
    private LoginPage loginPage;
    private GenericWorkspacePage workspacePage;
    
    @BeforeMethod
    public void setUp() {
        // Use PageProvider for dependency injection
        PageProvider pageProvider = new PageProvider();
        page = pageProvider.get();
        loginPage = new LoginPage(page);
        workspacePage = new GenericWorkspacePage(page);
    }
    
    @Test(description = "Test file upload functionality with various scenarios")
    public void testFileUploadFunctionality() {
        try {
            // Step 1: Login
            loginPage.navigateToLoginPage();
            loginPage.login(Configuration.getInstance().getProperty("userName"),
                          Configuration.getInstance().getProperty("passWord"));
            
            // Step 2: Create workspace
            String workspaceName = "FileUploadTest_" + System.currentTimeMillis();
            workspacePage.workspaceCreationMethod();
            
            // Step 3: Test file upload with valid file
            boolean uploadResult = workspacePage.workspaceFiles("/src/test/resources/files/1.9large_file.pdf");
            Assert.assertTrue(uploadResult, "File upload failed with valid PDF file");
            
            // Step 4: Test file upload with multiple files
            boolean multipleUploadResult = workspacePage.workspaceFiles("/src/test/resources/files/1.9large_file.pdf,/src/test/resources/files/11MB_TEXT.txt");
            Assert.assertTrue(multipleUploadResult, "Multiple file upload failed");
            
            // Step 5: Test file upload with invalid file path
            boolean invalidUploadResult = workspacePage.workspaceFiles("/invalid/path/file.pdf");
            Assert.assertFalse(invalidUploadResult, "File upload should have failed with invalid path");
            
        } catch (Exception e) {
            Assert.fail("File upload test failed: " + e.getMessage());
        }
    }
    
    @AfterMethod
    public void tearDown() {
        // PageProvider handles cleanup automatically
        if (page != null && !page.isClosed()) {
            page.close();
        }
    }
} 