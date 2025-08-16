package com.pandemic.cucumber.setup;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DriverSetup {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            try {
                // Automatically handles downloading and setting path for ChromeDriver
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            } catch (Exception e) {
                System.err.println("Error while initializing WebDriver: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return driver;
    }

    public static void quitDriver() {
        try {
            if (driver != null) {
                driver.quit();
                driver = null;
            }
        } catch (Exception e) {
            System.err.println("Error while quitting WebDriver: " + e.getMessage());
        }
    }
}


