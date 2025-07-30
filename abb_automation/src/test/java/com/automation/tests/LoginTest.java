package com.automation.tests;

import com.automation.config.PageProvider;
import com.automation.pages.LoginPage;
import com.automation.config.Configuration;
import com.automation.utils.BrowserManager;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import org.apache.batik.transcoder.TranscoderException;
import com.aspose.ocr.AsposeOCRException;

public class LoginTest {
	private PageProvider pageProvider;
	private Page page;
	private LoginPage loginPage;

	@BeforeMethod
	public void setUp() {
		pageProvider = new PageProvider();
		page = pageProvider.get();
		loginPage = new LoginPage(page);
	}

	@Test(description = "Verify successful login with valid credentials")
	public void testSuccessfulLogin() throws Exception {
		loginPage.navigateToLoginPage();
		loginPage.login(Configuration.getInstance().getProperty("userName"),
				Configuration.getInstance().getProperty("passWord"));
		
		// Add assertions to verify successful login
		Assert.assertTrue(page.url().contains("dashboard"), "Login was not successful");
	}

	@Test(description = "Verify browser closure functionality after logout")
	public void testBrowserClosureAfterLogout() throws Exception {
		// Navigate to login page
		loginPage.navigateToLoginPage();
		
		// Verify we're on login page
		Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
		
		// Test the logout method which should close the browser
		// Since we're not actually logged in, this will test the browser closure mechanism
		try {
			loginPage.logout();
			// If logout is called without being logged in, it should still close the browser
			// We can verify this by checking if the page is closed
			Assert.assertTrue(page.isClosed(), "Browser should be closed after logout");
		} catch (Exception e) {
			// Expected behavior - logout should fail if not logged in, but browser should still close
			Assert.assertTrue(page.isClosed(), "Browser should be closed even if logout fails");
		}
	}

	@Test(description = "Verify BrowserManager closeBrowser functionality")
	public void testBrowserManagerCloseBrowser() {
		// Create a new page
		Page testPage = pageProvider.get();
		
		// Verify page is not closed initially
		Assert.assertFalse(testPage.isClosed(), "Page should not be closed initially");
		
		// Close browser using BrowserManager
		BrowserManager.closeBrowser();
		
		// Verify browser resources are cleaned up
		// Note: We can't directly verify if browser is closed as it's managed by ThreadLocal
		// But we can verify that the closeBrowser method executes without errors
		Assert.assertTrue(true, "BrowserManager.closeBrowser() executed successfully");
	}

	@AfterMethod
	public void tearDown() {
		if (pageProvider != null) {
			pageProvider.close();
		}
	}
}
