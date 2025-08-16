package com.pandemic.cucumber.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class WaitUntil {

    private WebDriver driver;
    private WebDriverWait wait;

    public WaitUntil(WebDriver driver,int timeoutInSeconds) {
        this.driver=driver;
        this.wait=new WebDriverWait(driver,Duration.ofSeconds(timeoutInSeconds));
    }

    public WebElement visibilityOfElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement elementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean textToBePresent(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public boolean urlContains(String partialUrl) {
        return wait.until(ExpectedConditions.urlContains(partialUrl));
    }

    public boolean titleContains(String titlePart) {
        return wait.until(ExpectedConditions.titleContains(titlePart));
    }

    public boolean presenceOfElement(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator)) !=null;
    }

    public boolean alertIsPresent() {
        return wait.until(ExpectedConditions.alertIsPresent()) !=null;
    }
}
