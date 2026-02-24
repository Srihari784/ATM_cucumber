package com.atm.runners;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
 
@CucumberOptions(
    features = "src/test/resources",            // or specific file: "src/test/resources/atm_foftwaretest.feature"
    glue = {"com.atm.steps"},                   // step definitions package
    plugin = {
        "pretty",
        "summary",
        "html:target/cucumber-report.html",
        "json:target/cucumber-report.json"
    },
    monochrome = true
)
public class ATMTestRunner extends AbstractTestNGCucumberTests {
}