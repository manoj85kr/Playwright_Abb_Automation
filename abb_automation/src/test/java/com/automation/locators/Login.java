package com.automation.locators;

import com.automation.config.Configuration;

public class Login {

	// Selectors
	public static final String USERNAME_INPUT = "#username";
	public static final String PASSWORD_INPUT = "#password";
	public static final String LOGIN_BUTTON = "//button[@type='submit' and @name='action' and @value='default' and text()='Login']";
	public static final String ERROR_MESSAGE = ".error-message";

	// CAPTCHA Selectors
	public static final String CAPTCHA_FRAME = "//img[@alt='captcha']";
	public static final String CAPTCHA_CHECKBOX = "//input[@type='text' and @name='captcha' and @id='captcha']";
	public static final String CAPTCHA_SOLVED = ".recaptcha-checkbox-checked";

	// Login Selectors
	public static final String welcome_Message = "//*[contains(text(),'Welcome, Manoj')]";
	public static final String logout_Avatar = "//*[@data-testid='appbar-user-profile-icon']";
	public static final String logout_Menu = "//*[@data-testid='appbar-user-profile-menu-item-signout']";
	public static final String unified_Home_Page_Welcome_Screen = "//h1[contains(text(),'Log in to your Account')]";
	public static final String unified_Email_Field = "//input[@name='username']";
	public static final String unified_Password_Field = "//input[@name='password']";
	public static final String unified_Login_Button = "//button[@name='action']";
	public static final String unified_Login_Captcha_Text_Box = "//input[@type='text' and @name='captcha' and @id='captcha']";
	public static final String capcha_Src_Xpath = "//img[@alt='captcha']";
	public static final String unified_Project_Drop_Down = "//*[@data-testid='sidebar-org-project-dropdown']";
	public static final String unified_Project_Drop_Down_ProjectAIandGAI = "//li/div[contains(text(),'ProjectAIandGAI')]";

	// Dynamic project selector - will be constructed based on config
	public static String getProjectSelector() {
		String projectName = Configuration.getInstance().getProperty("projectname");
		return "//div[text()='" + projectName + "']";
	}

	public static final String prod_Sanity = "//div[text()='Prod Sanity']";

}
