package com.automation.locators;

public class Login_Page_Locators {

	public static final String sign_In_With_Google = "//button/span[contains(text(),'Sign In with Google')]";

	public static final String email_Input = "//input[@id='identifierId']";

	public static final String next_Button = "//button/span[contains(text(),'Next')]";

	public static final String password_Input = "//input[@name='Passwd']";

	public static final String welcome_Message = "//*[contains(text(),'Welcome, Manoj')]";

	public static final String logout_Avatar = "//*[@data-testid='appbar-user-profile-icon']";

	public static final String logout_Menu = "//*[@data-testid='appbar-user-profile-menu-item-signout']";

	public static final String unified_Home_Page_Welcome_Screen = "//h1[contains(text(),'Log in to your Account')]";

	public static final String unified_Email_Field = "//input[@name='username']";

	public static final String unified_Password_Field = "//input[@name='password']";

	public static final String unified_Login_Button = "//button[@name='action']";

	public static final String unified_Login_Screen_Success_Message = "//*[contains(text(),'Welcome, TestAccountsQA')]";

	public static final String capcha_Src_Xpath = "//img[@alt='captcha']";

}
