package com.automation.stepdefs;

import com.automation.pages.QNAGenerationPage;
import com.automation.pages.TestContext;
import com.automation.utils.TabNavigationHelper;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class QNAGenerationSteps {
	private static final Logger logger = LogManager.getLogger(QNAGenerationSteps.class);
	private final QNAGenerationPage qnaGenerationPage;
	private final TabNavigationHelper tabNavigationHelper;

	public QNAGenerationSteps(TestContext testContext) {
		this.qnaGenerationPage = new QNAGenerationPage(testContext);
		this.tabNavigationHelper = new TabNavigationHelper(testContext.getPage());
	}

	@And("the user clicks on the upload Questions button to navigate to the QNA generation prompt")
	public void userClicksUploadQuestionsButton() {
		Assert.assertTrue(qnaGenerationPage.clickUploadQuestionsButton(), "Failed to click Upload Questions button");
	}

	@And("the user clicks on the select Content Tag to view the tags")
	public void userClicksSelectContentTag() {
		Assert.assertTrue(qnaGenerationPage.clickSelectContentTag(), "Failed to click Select Content Tag");
	}

	@When("the user navigates to the Evaluate tab")
	public void the_user_navigates_to_the_Teach_tab() throws Exception {
		tabNavigationHelper.navigateToEvaluateTab();
	}

	@And("the user selects the {string} from the Content Tag dropdown")
	public void userSelectsContentTag(String tagName) {
		Assert.assertTrue(qnaGenerationPage.selectContentTag(tagName), "Failed to select content tag: " + tagName);
	}

	@And("the user upload the file in the upload Question Field")
	public void userUploadsFile() {
		// File path should be parameterized or set via context; using a placeholder
		// here
		String filePath = "src/test/resources/files/Gupshup_Question_Upload.csv";
		Assert.assertTrue(qnaGenerationPage.uploadQuestionFile(filePath), "Failed to upload question file");
	}

	@And("the user view the file upload success message as {string}")
	public void userViewsFileUploadSuccessMessage(String expectedMessage) {
		Assert.assertTrue(qnaGenerationPage.isFileUploadSuccessMessageVisible(),
				"File upload success message not visible");
	}

	@And("the user able to click on the generate button")
	public void userClicksGenerateButton() {
		Assert.assertTrue(qnaGenerationPage.clickGenerateButton(), "Failed to click Generate button");
	}

	@And("the user able to view the QNA Generate Progress Loader")
	public void userViewsQNAGenerateProgressLoader() {
		Assert.assertTrue(qnaGenerationPage.isQNAGenerateProgressLoaderVisible(),
				"QNA Generate Progress Loader not visible");
	}
}