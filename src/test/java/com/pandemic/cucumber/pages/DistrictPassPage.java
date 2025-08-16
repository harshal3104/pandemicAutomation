package com.pandemic.cucumber.pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.pandemic.cucumber.utils.Log;

public class DistrictPassPage {
    WebDriver driver;
    static Logger logger=Log.getLogger(DistrictPassPage.class);

    public DistrictPassPage(WebDriver driver) {
        this.driver=driver;
        PageFactory.initElements(driver, this);
        logger.info("DistrictPassPage initialized");
    }

    public void navigateToPage() {
        driver.get("https://webapps.tekstac.com/SeleniumApp2/Pandemic/DistrictPass.html");
        logger.info("Navigated to District Pass page");
    }

    @FindBy(id="name")
    WebElement nameField;

    @FindBy(id="email")
    WebElement emailField;

    @FindBy(id="mobile1")
    WebElement mobile1Field;

    @FindBy(id="mobile2")
    WebElement mobile2Field;

    @FindBy(id="mobile3")
    WebElement mobile3Field;

    @FindBy(id="district")
    WebElement districtDropdown;

    @FindBy(id="Gender_0")
    WebElement genderMaleRadio;

    @FindBy(id="Gender_1")
    WebElement genderFemaleRadio;

    @FindBy(id="Gender_2")
    WebElement genderOthersRadio;

    @FindBy(id="aadhaar")
    WebElement aadhaarField;

    @FindBy(id="reason")
    WebElement reasonDropdown;

    @FindBy(id="submitDistrict")
    WebElement submitButton;

    public void enterName(String name) {
        nameField.clear();
        nameField.sendKeys(name);
        logger.debug("Entered name: "+name);
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
        logger.debug("Entered email: "+email);
    }

    public void enterMobile1(String m1) {
        mobile1Field.clear();
        mobile1Field.sendKeys(m1);
        logger.debug("Entered mobile1: "+m1);
    }

    public void enterMobile2(String m2) {
        mobile2Field.clear();
        mobile2Field.sendKeys(m2);
        logger.debug("Entered mobile2: "+m2);
    }

    public void enterMobile3(String m3) {
        mobile3Field.clear();
        mobile3Field.sendKeys(m3);
        logger.debug("Entered mobile3: "+m3);
    }

    public void selectDistrict(String district) {
        new Actions(driver).moveToElement(districtDropdown).click().perform();
        new Select(districtDropdown).selectByVisibleText(district);
        logger.debug("Selected district: "+district);
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("Female")) {
            genderFemaleRadio.click();
        } else if (gender.equalsIgnoreCase("Male")) {
            genderMaleRadio.click();
        } else if (gender.equalsIgnoreCase("Others")) {
            genderOthersRadio.click();
        }
        logger.debug("Selected gender: "+gender);
    }

    public void enterAadhaar(String aadhaar) {
        aadhaarField.clear();
        aadhaarField.sendKeys(aadhaar);
        logger.debug("Entered Aadhaar: "+aadhaar);
    }

    public void selectReason(String reason) {
        new Actions(driver).moveToElement(reasonDropdown).click().perform();
        new Select(reasonDropdown).selectByVisibleText(reason);
        logger.debug("Selected reason: "+reason);
    }

    public void clickSubmit() {
        submitButton.click();
        logger.info("Clicked submit button");
    }

    public void fillForm(String name, String email, String m1, String m2, String m3,String district, String gender, 
    		String aadhaar, String reason) {
        logger.info("Filling District Pass form...");
        enterName(name);
        enterEmail(email);
        enterMobile1(m1);
        enterMobile2(m2);
        enterMobile3(m3);
        selectDistrict(district);
        selectGender(gender);
        enterAadhaar(aadhaar);
        selectReason(reason);
    }

    public String getSelectedReason() {
        Select select=new Select(reasonDropdown);
        String reason=select.getFirstSelectedOption().getText();
        logger.debug("Retrieved selected reason: "+reason);
        return reason;
    }

    public String getSelectedGender() {
        String gender="None";
        if (genderMaleRadio.isSelected()) {
            gender="Male";
        } else if (genderFemaleRadio.isSelected()) {
            gender="Female";
        } else if (genderOthersRadio.isSelected()) {
            gender="Others";
        }
        logger.debug("Retrieved selected gender: "+gender);
        return gender;
    }

    public WebElement getReasonDropdown() {
        return reasonDropdown;
    }

    public boolean isGenderMaleSelected() {
        return genderMaleRadio.isSelected();
    }

    public boolean isGenderFemaleSelected() {
        return genderFemaleRadio.isSelected();
    }

    public boolean isGenderOthersSelected() {
        return genderOthersRadio.isSelected();
    }
}
