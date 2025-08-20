package com.automation.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.asserts.SoftAssert;
import java.io.IOException;
import java.lang.reflect.Method;

import com.automation.pages.CreateEntitiesPage;
import com.automation.pages.CreateIntentPage;
import com.automation.utils.TestLogger;
import com.automation.utils.ScreenshotUtil;

public class CreateEntitiesWorkspaceTest extends BaseTest {

	private CreateEntitiesPage entities;

	@BeforeMethod
	public void setUp(Method method) {
		TestLogger.testStart(method.getName());
		entities = new CreateEntitiesPage(driver);
		softAssert = new SoftAssert();
	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE || softAssert != null) { // Check for soft assertion failures
			ScreenshotUtil.captureScreenshotOnFailure(driver, result.getName());
			TestLogger.error("Test failed: " + result.getName(), result.getThrowable());
		}
		TestLogger.testEnd(result.getName(), result.getStatus() == ITestResult.SUCCESS ? "PASSED" : "FAILED");
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 1, description = "TC_MW_228: Verify user able to view & click on the Create Entity button and Navigates to the create entity page")
	public void TC_MW_228_Verify_Create_Entity_Button_Navigation(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest(
				"TC_MW_228: Verify user able to view & click on the Create Entity button and Navigates to the create entity page");
		verifyAssertion(entities
				.Verify_user_able_to_view_click_on_the_Create_Entity_button_and_Navigates_to_the_create_entity_page(),
				"Verify user able to view & click on the Create Entity button and Navigates to the create entity page",
				"TC_MW_228", context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 2, description = "TC_MW_229/TC_MW_230: Verify user able to edit the FAQ intent and update the description")
	public void TC_MW_229_230_Verify_FAQ_Intent_Editing(ITestContext context) throws InterruptedException, IOException {
		test = extent
				.createTest("TC_MW_229/TC_MW_230: Verify user able to edit the FAQ intent and update the description");
		verifyAssertion(entities.verify_user_able_to_edit_the_FAQ_intent_and_update_the_description(),
				"verify user able to edit the FAQ intent and update the description"
						+ "verify user able to generate utterances in the FAQ intent",
				"TC_MW_229/TC_MW_230", context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 3, description = "TC_MW_231/TC_MW_232/TC_MW_233: Verify fields and buttons on create entity page")
	public void TC_MW_231_232_233_Verify_Create_Entity_Page_Fields(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("TC_MW_231/TC_MW_232/TC_MW_233: Verify fields and buttons on create entity page");
		verifyAssertion(entities
				.Verify_user_able_to_view_Name_Label_as_text_field_Type_Label_as_dropdown_Description_Label_as_a_text_area_Mapped_Intent_Label_as_a_Dropdown_and_Additional_Parameters_optional_Label_as_collapse_and_expand_section(),
				"Verify user able to view Name Label as text field,Type Label as dropdown,Description Label as a text area,Mapped Intent Label as a Dropdown and Additional Parameters (optional) Label as collapse and expand section"
						+ "Verify user should be able to view Save&Train button."
						+ "Verify Save&Train button is enabled only all the mandatory fields are filled.",
				"TC_MW_231/TC_MW_232/TC_MW_233", context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 4, description = "TC_MW_234-TC_MW_254: Verify Entities Name and Description field validations")
	public void TC_MW_234_254_Verify_Name_Description_Validations(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("TC_MW_234-TC_MW_254: Verify Entities Name and Description field validations");
		verifyAssertion(entities.ToVerifyEntitiesNameDescriptionFieldValidations(),
				"Verify user able to enter the Entity Name field with valid Text."
						+ "Verify user able to enter the 3 Minimum character limit in the Entity Name Field"
						+ "Verify user should be able to view the error message when user enters below the character limit as Please ensure the Entity name has a minimum of 3 characters."
						+ "Verify user should be able to enter 50 character as maximum character limit in the Enity Name field."
						+ "Verify user should able to view the error message Maximum characters exceeded.Please ensure the Entity name is within 50 characters.if the character limit is exceeded in the Entity Name field."
						+ "Verify user should able to enter the Entity Name with Special Characters like @#$%()_-.Please enter valid characters. Only alphanumeric, underscore and hyphen are allowed. message should be displayed"
						+ "Verify user should be able to enter Entity name in the Entity Name field."
						+ "Verify user should not be able to proceed further without entering the Entity Name field."
						+ "Verify user should be able to view the mandatory message To proceed ahead,please enter the Entity name. when Entity Name field is left empty."
						+ "Verify user should see the error message Please enter valid characters. Only alphanumeric, underscore and hyphen are allowed., if empty spaces is given in the Entity Name field."
						+ "Verify Case sensitive characters are allowed in the Entity Name field."
						+ "Verify user should be able to enter 500 char as maximum character limit in the Entity Description field."
						+ "Verify user should able to view the error message Maximum characters exceeded.Please ensure the Entity description is within 500 characters. if the character limit is exceeded in the Entity Description field."
						+ "Verify user able to enter the 15 Minimum character limit in the Entity Description Field"
						+ "Verify user should be able to view the error message when user enters below the character limit as Please ensure the Entity description has a minimum of 15 characters."
						+ "Verify user should able to enter the \"Entity Description\" with Special Characters like @#$%()_-"
						+ "Verify user should be able to Apha_Numberic values in the Entity Description field."
						+ "Verify user should not be able to proceed further without entering the Entity Description field."
						+ "Verify user should be able to view the mandatory message To proceed ahead, please enter the Entity description., when Entity Description field is left empty."
						+ "Verify user able to enter the Entity Description field with valid Text.",
				"TC_MW_234/TC_MW_235/TC_MW_236/TC_MW_237/TC_MW_238/TC_MW_239/TC_MW_240/TC_MW_241/TC_MW_242/TC_MW_243/TC_MW_244/TC_MW_246/TC_MW_247/TC_MW_248/TC_MW_249/TC_MW_250/TC_MW_251/TC_MW_252/TC_MW_253/TC_MW_254",
				context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 5, description = "TC_MW_245/TC_MW_255/TC_MW_256/TC_MW_257: Verify Intent Type dropdown validations")
	public void TC_MW_245_257_Verify_Intent_Type_Dropdown(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("TC_MW_245/TC_MW_255/TC_MW_256/TC_MW_257: Verify Intent Type dropdown validations");
		verifyAssertion(entities.intentTypeDropDownvalidations(),
				"Verify user should be able to click on the Type dropdown to choose between Intent Related and Global"
						+ "Verify user able to view the dropdown with Mapped Intent as default values."
						+ "Verify user able to click on the dropdown in the Mapped Intent."
						+ "Verify user able to view the created intent in Intent Screens should be available in the Dropdown.",
				"TC_MW_245/TC_MW_255/TC_MW_256/TC_MW_257", context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 6, description = "TC_MW_258/TC_MW_259: Verify Mapped Intent dropdown validations")
	public void TC_MW_258_259_Verify_Mapped_Intent_Dropdown(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("TC_MW_258/TC_MW_259: Verify Mapped Intent dropdown validations");
		verifyAssertion(entities.mappedIntentDropdownValidations(),
				"Verify user able to Choose the value from the Mapped Intent Dropdown."
						+ "Verify user able to change the value in the dropdown again by selecting the value in the dropdown.",
				"TC_MW_258/TC_MW_259", context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 7, description = "TC_MW_260-TC_MW_303: Verify Additional Parameters validations")
	public void TC_MW_260_303_Verify_Additional_Parameters(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("TC_MW_260-TC_MW_303: Verify Additional Parameters validations");
		verifyAssertion(entities.additionalParametersValidations(),
				"Verify user should be able to click on the Additional Parameters accordion to expand and collapse the section."
						+ "Verify user should be able to view the Sample values label as field."
						+ "Verify user able to add values in the Sample values in the field."
						+ "Verify user able to view the added Sample values in the field."
						+ "Verify user should be able to add Special characters in the Sample values field."
						+ "Verify user should be able to add Alpha_Numeric charcaters in the Sample values field."
						+ "Verify user should be able to remove the added Sample values by clicking on the Close button on the values."
						+ "Verify user should be able to add No limit in the Sample values field."
						+ "Verify user can leave Sample values field is left as its not mandatory"
						+ "Verify user should not be able to view mandatory message if the Sample values field is entered with whitespaces."
						+ "Verify user should be able to enter and view the 30 characters including spaces in the created Sample values field."
						+ "Verify user should not be able to enter more than 30 characters."
						+ "Verify user able to view the validations in the Additional Parameters section."
						+ "Verify user hovers on the i button next to the validations, message should be displayed."
						+ "Verify user should be able to view the Extended values below the Validations."
						+ "Verify user should be able to view the Root Value label and Accepted Value label as field."
						+ "Verify user should be able to enter 30 Character as maximum character limit in the Root Value field."
						+ "Verify user should able to view the error message Maximum characters exceeded.Please ensure the Root value is within 30 characters. if the character limit is exceeded in the Root Value field."
						+ "Verify user should able to enter the Root Value with Special Characters like @#$%()_-."
						+ "Verify user should be able to Apha_Numberic values in the Root Value field."
						+ "Verify user should not be able to proceed further without entering the Root Value field."
						+ "Verify user should be able to view the mandatory message Required, when Root Value field is left empty."
						+ "Verify user should see the error message Required, if empty spaces is given in the Root Value field."
						+ "Verify Case sensitive characters are allowed in the Root Value field."
						+ "Verify user should be able to view the Accepted value label as field."
						+ "Verify user able to add values in the Accepted value in the field."
						+ "Verify user able to add values in the Accepted value in the field."
						+ "Verify user should be able to remove the added Accepted value by clicking on the Close button on the values."
						+ "Verify user should be able to add 30 character in the Accepted value field."
						+ "Verify user should be able to add Special characters in the Accepted value field."
						+ "Verify user should be able to add Alpha_Numeric charcaters in the Accepted value field."
						+ "Verify user should be able to view message as required if the Accepted value field is left empty."
						+ "Verify user should be able to view message as required if the Accepted value field is entered with whitespaces."
						+ "Verify user should be able to view the Maximum 30 characters allowed in the created Accepted value field."
						+ "Verify user should be able to enter the character above 30 characters"
						+ "Verify user able to view the added Accepted value in the field."
						+ "Verify user able to enter the Root Value field with valid Text."
						+ "Verify user should be able to click on +Add values."
						+ "Verify user should be able to view the another row of Root Value and Accepted value is displays."
						+ "Verify user should be able to create maximum row of Root Value and Accepted value by clicking pon the +Add values"
						+ "Verify user should be able to click on the Delete icon on Addvalues to remove the row"
						+ "Verify user shoul be able to view the Regex label as field."
						+ "Verify user should be able to provide valid regex input for input as abc valid Regex Pattern is [a-z-]+"
						+ "Verify user should be able to view the Save & Train button as enabled, once all the data is entered.",
				"TC_MW_260/TC_MW_261/TC_MW_262/TC_MW_263/TC_MW_264/TC_MW_265/TC_MW_266/TC_MW_267/TC_MW_268/TC_MW_269/TC_MW_270/TC_MW_271/TC_MW_272/TC_MW_273/TC_MW_274/TC_MW_275/TC_MW_276/TC_MW_277/TC_MW_278/TC_MW_279/TC_MW_280/TC_MW_281/TC_MW_282/TC_MW_283/TC_MW_284/TC_MW_285/TC_MW_286/TC_MW_287/TC_MW_288/TC_MW_289/TC_MW_290/TC_MW_291/TC_MW_292/TC_MW_293/TC_MW_294/TC_MW_295/TC_MW_296/TC_MW_297/TC_MW_298/TC_MW_299/TC_MW_300/TC_MW_301/TC_MW_302/TC_MW_303",
				context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 8, description = "TC_MW_304-TC_MW_331: Verify Entities Intent Type validations")
	public void TC_MW_304_331_Verify_Entities_Intent_Type_Validations(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("TC_MW_304-TC_MW_331: Verify Entities Intent Type validations");
		verifyAssertion(entities.entitiesIntentTypeValidations(),
				"Verify user clicks on other tabs without saving, it should shows the prompt to the user."
						+ "Verify user clicks on Yes, it will cancel the Entity creation and navigates back to the Entities Screen"
						+ "Verify user clicks on No button, it should remain in the same page"
						+ "Verify user click on save it should save the created Entities and shows the message as {Entity_Name} Created Successfully"
						+ "Verify once the intent is created it should land on the List of Entities Page."
						+ "Verify user able to view the created Entities under the Intent Related Entities"
						+ "Verify user able to view the created Entities under the Mapped Intent."
						+ "Verify user should be able to click on edit icon in the Entities."
						+ "Verify user should navigate to the Edit page of the Entities Screen with Edit Entity page."
						+ "Verify user can be able to edit Entites and change / update the Type labeled dropdown values. Only if the entities Type is Intent related he can change to Global Entities and cannot change entities from Global Entities to Intent related Entities"
						+ "Verify_user_should_not_be_edit_the_Name_label_field_User_cant_be_able_to_change_and_update_the_Entites_Name"
						+ "Verify user can able to edit Entites and change / update the Description labeled field."
						+ "Verify user can able to edit Entites and change / update the Mapped Intent labeled field.Only, if the entity is Intent related entity."
						+ "Verify user can able to edit Entites and change / update the Additional Parameters >> Sample values labeled field."
						+ "Verify user can able to edit Entites and change / update the Additional Parameters >> validations labeled field."
						+ "Verify user can able to edit Entites and change / update the Additional Parameters>>regex labeled field."
						+ "Verify user can click on Save & Train button, To view the changes in the Entities"
						+ "Verify user able to view and create a Entities with Type as Global"
						+ "Verify user able to view the success message on Edit entities"
						+ "Verify when user able to going back without saving:- A pop up to show You have unsaved changes Would you like to continue. Yes or No options.",
				"TC_MW_304/TC_MW_305/TC_MW_306/TC_MW_307/TC_MW_308/TC_MW_309/TC_MW_310/TC_MW_311/TC_MW_314/TC_MW_315/TC_MW_316/TC_MW_317/TC_MW_318/TC_MW_319/TC_MW_320/TC_MW_321/TC_MW_322/TC_MW_323/TC_MW_324/TC_MW_330/TC_MW_331",
				context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 9, description = "TC_MW_325/TC_MW_326/TC_MW_327: Verify Intent Related to Global Related validations")
	public void TC_MW_325_327_Verify_Intent_Related_Global_Validations(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("TC_MW_325/TC_MW_326/TC_MW_327: Verify Intent Related to Global Related validations");
		verifyAssertion(entities.intentRelatedToGlobalReletedValidations(),
				"Verify user able to add multiple Intents towards the Entites which created as Global"
						+ "Verify user able to add maximum number of Intent that the user has created for that workspace. Intents for the Entities created as Global."
						+ "Verify user should not be able to change Entities which is created as Global entity to Intent-Related entity and in this case, the Intent related entity option would be in disabled.",
				"TC_MW_325/TC_MW_326/TC_MW_327", context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 10, description = "TC_MW_328/TC_MW_329: Verify Create Intent first message")
	public void TC_MW_328_329_Verify_Create_Intent_First_Message(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("TC_MW_328/TC_MW_329: Verify Create Intent first message");
		verifyAssertion(entities.createIntentFirstMessage(),
				"Verify if no intent created and if the user is creating an entity, in this case the pop up with Please create the Intent first, in order to create any Entity with Cancel and Create Intent to create Intent first to be shown to the user.",
				"TC_MW_328/TC_MW_329", context, test, softAssert);
		softAssert.assertAll();
	}
}