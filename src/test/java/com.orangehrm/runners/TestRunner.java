package com.orangehrm.runners;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.orangehrm.stepdefinitions",
                "com.orangehrm.hooks"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-report/cucumber.html",
                "json:target/cucumber-report/cucumber.json",
                "timeline:target/cucumber-report/timeline"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}