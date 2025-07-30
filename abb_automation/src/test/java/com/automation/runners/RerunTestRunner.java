package com.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Test runner specifically for rerunning failed scenarios
 * Reads failed scenarios from target/failed_scenarios.txt and reruns them
 */
@CucumberOptions(
    features = "src/test/resources/features", 
    glue = { "com.automation.stepdefs", "com.automation.hooks" }, 
    plugin = { 
        "pretty", 
        "html:target/cucumber-reports/cucumber-pretty-rerun",
        "json:target/cucumber-reports/CucumberTestReport-rerun.json",
        "com.automation.listeners.CucumberExtentListener"
    }, 
    monochrome = true, 
    publish = true
)
@Listeners({
    com.automation.listeners.TestListener.class,
    com.automation.listeners.RetryListener.class
})
@Test(retryAnalyzer = com.automation.utils.RetryAnalyzer.class)
public class RerunTestRunner extends AbstractTestNGCucumberTests {
    
    /**
     * Override scenarios to only run failed scenarios from file
     */
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        try {
            // Read failed scenarios from file
            List<String> failedScenarios = readFailedScenarios();
            if (failedScenarios.isEmpty()) {
                System.out.println("No failed scenarios found to rerun");
                return new Object[0][0];
            }
            
            System.out.println("Rerunning " + failedScenarios.size() + " failed scenarios:");
            failedScenarios.forEach(System.out::println);
            
            // Filter scenarios to only include failed ones
            return Arrays.stream(super.scenarios())
                .filter(scenario -> {
                    String scenarioName = scenario[0].toString();
                    return failedScenarios.stream()
                        .anyMatch(failed -> scenarioName.contains(failed.trim()));
                })
                .toArray(Object[][]::new);
                
        } catch (Exception e) {
            System.err.println("Error reading failed scenarios: " + e.getMessage());
            return new Object[0][0];
        }
    }
    
    /**
     * Read failed scenarios from target/failed_scenarios.txt
     */
    private List<String> readFailedScenarios() throws IOException {
        String failedScenariosFile = "target/failed_scenarios.txt";
        if (!Files.exists(Paths.get(failedScenariosFile))) {
            System.out.println("Failed scenarios file not found: " + failedScenariosFile);
            return List.of();
        }
        
        return Files.readAllLines(Paths.get(failedScenariosFile))
            .stream()
            .filter(line -> !line.trim().isEmpty())
            .collect(Collectors.toList());
    }
} 