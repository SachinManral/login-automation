
package com.automation.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(

    // Location of feature files
    features = "src/test/resources/features",

    // Location of step definitions and hooks
    glue = {
        "com.automation.stepdefinitions",
        "com.automation.hooks"
    },

    // Reports configuration
    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json"
    },

    // Filter scenarios using tags
    tags = "@login",

    // Improve console output
    monochrome = true

)

public class TestRunner {

}
