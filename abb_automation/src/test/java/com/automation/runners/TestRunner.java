package com.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@CucumberOptions(features = "src/test/resources/features", glue = { "com.automation.stepdefs",
		"com.automation.hooks" }, plugin = { "pretty", "html:target/cucumber-reports/cucumber-pretty",
				"json:target/cucumber-reports/CucumberTestReport.json",
				"com.automation.listeners.CucumberExtentListener",
				"rerun:target/failed_scenarios.txt" }, tags = "@development", monochrome = true, publish = true)
@Listeners({
    com.automation.listeners.TestListener.class,
    com.automation.listeners.RetryListener.class
})
@Test(retryAnalyzer = com.automation.utils.RetryAnalyzer.class)
public class TestRunner extends AbstractTestNGCucumberTests {
	
	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {
		return super.scenarios();
	}
}
