package com.pandemic.cucumber.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver,String screenshotName) {
        String timestamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotPath="screenshots/"+screenshotName+"_"+timestamp+".png";
        File destFile=new File(screenshotPath);

        try {
            File srcFile=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            destFile.getParentFile().mkdirs(); 
            Files.copy(srcFile.toPath(),destFile.toPath());
        } catch (IOException e) {
            System.err.println("Failed to save screenshot: "+e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error during screenshot capture: "+e.getMessage());
        }

        return screenshotPath;
    }
}
