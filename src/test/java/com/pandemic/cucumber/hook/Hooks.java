package com.pandemic.cucumber.hook;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.pandemic.cucumber.setup.DriverSetup;
import com.pandemic.cucumber.utils.ExtentReportManager;
import com.pandemic.cucumber.utils.ScreenshotUtil;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.pandemic.cucumber.utils.ScreenshotUtil;
import org.openqa.selenium.OutputType;

import java.util.Base64;



import io.cucumber.java.*;
import java.nio.file.Files;
import java.nio.file.Paths;


import java.io.IOException;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {

    public static WebDriver driver;
    public static ExtentReports extent;
    public static ExtentTest test;

    

    @Before
    public void setUp(Scenario scenario) {
        try {
            extent=ExtentReportManager.getInstance();
            test=extent.createTest(scenario.getName());
            driver=DriverSetup.getDriver();
        } catch (Exception e) {
            System.err.println("Error during @Before hook: "+e.getMessage());
            e.printStackTrace();
        }
    }
    
    
    
    
    @AfterStep
    public void afterEachStep(Scenario scenario) {
        try {
            if (scenario.isFailed()) {

            	String screenshotPath = ScreenshotUtil.captureScreenshot(driver, scenario.getName());
            	String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);

            	test.fail("Step failed")
            	    .addScreenCaptureFromBase64String(base64Screenshot, "Click above to view Failure Screenshot");


            } else {
                test.pass("Step passed.");
            }
        } catch (Exception e) {
            System.err.println("Error in @AfterStep: "+e.getMessage());
            e.printStackTrace();
        }
    }
    
    

     

    
    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                test.fail("Scenario failed: "+scenario.getName());
            } else {
                test.pass("Scenario passed.");
            }
        } catch (Exception e) {
            System.err.println("Error while logging scenario result: "+e.getMessage());
        }

        try {
            extent.flush(); 
        } catch (Exception e) {
            System.err.println("Error while flushing Extent report: "+e.getMessage());
        }

        try {
            DriverSetup.quitDriver();
        } catch (Exception e) {
            System.err.println("Error while quitting WebDriver: "+e.getMessage());
        }
    }


}


