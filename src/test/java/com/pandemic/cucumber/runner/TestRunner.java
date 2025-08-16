package com.pandemic.cucumber.runner;

import org.testng.annotations.DataProvider;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features="src/test/java/com/pandemic/cucumber/features",
    glue={"com.pandemic.cucumber.definitions", "com.pandemic.cucumber.hook"},
    plugin={"pretty","json:target/cucumber-report.json",
            "html:target/cucumber-reports.html",
            },
    monochrome=true,
    
    tags = "@Smoke or @Regression"
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel=false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
  

