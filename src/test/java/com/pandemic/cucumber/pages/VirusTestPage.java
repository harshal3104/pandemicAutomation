package com.pandemic.cucumber.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.apache.log4j.Logger;
import com.pandemic.cucumber.utils.Log;


public class VirusTestPage {

    private WebDriver driver;
    private static final Logger logger=Log.getLogger(VirusTestPage.class);

    public VirusTestPage(WebDriver driver) {
        this.driver=driver;
    }

    public void navigateToPage() {
        logger.info("Navigating to virus test page");
        driver.get("https://webapps.tekstac.com/SeleniumApp2/Pandemic/Test.html");
    }

    public void selectAgeAbove60(String option) {
        logger.info("Selecting Age Above 60: "+option);
        if (option.equalsIgnoreCase("Yes")) {
            driver.findElement(By.id("aboveyes")).click();
        } else {
            driver.findElement(By.id("aboveno")).click();
        }
    }

    public void selectAgeBelow10(String option) {
        logger.info("Selecting Age Below 10: "+option);
        if (option.equalsIgnoreCase("Yes")) {
            driver.findElement(By.id("belowyes")).click();
        } else {
            driver.findElement(By.id("belowno")).click();
        }
    }

    public void selectLivingSituation(String option) {
        logger.info("Selecting living situation: "+option);
        Select dropdown=new Select(driver.findElement(By.id("livingwith")));
        dropdown.selectByVisibleText(option);
    }

    public void clickLivingDropdown() {
        logger.info("Clicking living dropdown");
        driver.findElement(By.id("livingwith")).click();
    }

    public String getSelectedLivingOption() {
        Select dropdown=new Select(driver.findElement(By.id("livingwith")));
        String selected=dropdown.getFirstSelectedOption().getText();
        logger.info("Selected living option: "+selected);
        return selected;
    }

    public void selectContactWithConfirmed(String option) {
        logger.info("Selecting contact with confirmed case: "+option);
        if (option.equalsIgnoreCase("Yes")) {
            driver.findElement(By.id("contactyes")).click();
        } else {
            driver.findElement(By.id("contactno")).click();
        }
    }

    public boolean isContactYesSelected() {
        boolean selected=driver.findElement(By.id("contactyes")).isSelected();
        logger.info("Is contactYes selected? "+selected);
        return selected;
    }

    public boolean isContactNoSelected() {
        boolean selected=driver.findElement(By.id("contactno")).isSelected();
        logger.info("Is contactNo selected? "+selected);
        return selected;
    }

    public void selectSymptom(String symptom) {
        logger.info("Selecting symptom: "+symptom);
        String symptomId;

        switch (symptom.toLowerCase().trim()) {
            case "feeling tired or week":
                symptomId="symptom1";
                break;
            case "persistent cough":
                symptomId="symptom2";
                break;
            case "runny nose":
                symptomId="symptom3";
                break;
            case "head ache":
                symptomId="symptom4";
                break;
            case "loss of taste or smell":
                symptomId="symptom5";
                break;
            default:
                logger.error("Unknown symptom: "+symptom);
                throw new IllegalArgumentException("Unknown symptom: "+symptom);
        }

        WebElement checkbox=driver.findElement(By.id(symptomId));
        if (!checkbox.isSelected()) {
            checkbox.click();
            logger.info("Checkbox selected: "+symptomId);
        } else {
            logger.info("Checkbox already selected: "+symptomId);
        }
    }

    public void clickSubmit() {
        logger.info("Clicking on Submit button");
        driver.findElement(By.id("VirusTest")).click();
    }

    public void selectSymptomIfNotSelectedFromHelper(String symptom) {
        logger.info("Helper: Selecting symptom if not already selected: "+symptom);
        WebElement checkbox=getSymptomCheckbox(symptom);
        if (checkbox !=null && !checkbox.isSelected()) {
            checkbox.click();
            logger.info("Checkbox selected from helper");
        }
    }

    public void deselectSymptom(String symptom) {
        logger.info("Deselecting symptom: "+symptom);
        WebElement checkbox=getSymptomCheckbox(symptom);
        if (checkbox !=null && checkbox.isSelected()) {
            checkbox.click();
            logger.info("Checkbox deselected");
        }
    }

    public boolean isSymptomSelected(String symptom) {
        WebElement checkbox=getSymptomCheckbox(symptom);
        boolean selected=checkbox !=null && checkbox.isSelected();
        logger.info("Is symptom selected ("+symptom+"): "+selected);
        return selected;
    }

    private WebElement getSymptomCheckbox(String symptom) {
        logger.info("Getting checkbox element for symptom: "+symptom);
        switch (symptom.toLowerCase()) {
            case "feeling tired or week":
                return driver.findElement(By.id("symptom1"));
            case "persistent cough":
                return driver.findElement(By.id("symptom2"));
            default:
                logger.warn("Symptom not recognized in helper: "+symptom);
                return null;
        }
    }
}
