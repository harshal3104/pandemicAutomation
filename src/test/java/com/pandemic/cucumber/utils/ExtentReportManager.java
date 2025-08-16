package com.pandemic.cucumber.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static ExtentTest test;

    public static ExtentReports getInstance() {
        if (extent==null) {
            try {
                String timestamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                String reportDir=System.getProperty("user.dir")+"/reports/";
                new File(reportDir).mkdirs();
                String reportPath=reportDir+"ExtentReport_"+timestamp+".html";

                ExtentSparkReporter sparkReporter=new ExtentSparkReporter(reportPath);
                sparkReporter.config().setReportName("Pandemic Automation Report");
                sparkReporter.config().setDocumentTitle("Test Execution Report");

                extent=new ExtentReports();
                extent.attachReporter(sparkReporter);
            } catch (Exception e) {
                System.err.println("Error setting up ExtentReports: "+e.getMessage());
                e.printStackTrace();
            }
        }
        return extent;
    }
    
 // method to create a test node
    public static void createTest(String scenarioName) {
        test = extent.createTest(scenarioName);
    }

    // method to retrieve the current test
    public static ExtentTest getTest() {
        return test;
    }

	
}
