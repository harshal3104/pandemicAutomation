package com.pandemic.cucumber.definitions;

import com.pandemic.cucumber.excelUtil.ExcelUtil;
import com.pandemic.cucumber.hook.Hooks;
import com.pandemic.cucumber.pages.DistrictPassPage;

import io.cucumber.java.en.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.List;

public class DistrictStepDefinitions {

    WebDriver driver=Hooks.driver;
    DistrictPassPage districtPage;
    List<List<String>> testData;

    @Given("Start chrome for district test")
    public void start_chrome_for_district_test() {
        driver=Hooks.driver;
        driver.manage().window().maximize();
        districtPage=new DistrictPassPage(driver);
    }

    @And("navigate to district pass page")
    public void navigate_to_district_pass_page() {
        districtPage=new DistrictPassPage(driver);
        districtPage.navigateToPage();
        testData = ExcelUtil.getTestDataWithoutHeader("src/test/resources/testdata/TestData.xlsx", "Sheet1");
    }

    @When("user enters invalid name from excel row {string}")
    public void user_enters_invalid_name_from_excel_row(String rowIndex) {
        int row=Integer.parseInt(rowIndex);
        districtPage.enterName(testData.get(row).get(0));
    }

    @And("user enters valid email from excel row {string}")
    public void user_enters_valid_email_from_excel_row(String rowIndex) {
        int row=Integer.parseInt(rowIndex);
        districtPage.enterEmail(testData.get(row).get(1));
    }

    @And("user enters valid mobile1, mobile2, mobile3 from excel row {string}")
    public void user_enters_valid_mobile_from_excel_row(String rowIndex) {
        int row=Integer.parseInt(rowIndex);
        districtPage.enterMobile1(testData.get(row).get(2));
        districtPage.enterMobile2(testData.get(row).get(3));
        districtPage.enterMobile3(testData.get(row).get(4));
    }

    @And("user selects district from excel row {string}")
    public void user_selects_district_from_excel_row(String rowIndex) {
        int row=Integer.parseInt(rowIndex);
        districtPage.selectDistrict(testData.get(row).get(5));
    }

    @And("user selects gender from excel row {string}")
    public void user_selects_gender_from_excel_row(String rowIndex) {
        int row=Integer.parseInt(rowIndex);
        districtPage.selectGender(testData.get(row).get(6));
    }

    @And("user enters valid Aadhaar number from excel row {string}")
    public void user_enters_valid_aadhaar_from_excel_row(String rowIndex) {
        int row=Integer.parseInt(rowIndex);
        districtPage.enterAadhaar(testData.get(row).get(7));
    }

    @And("user selects reason from excel row {string}")
    public void user_selects_reason_from_excel_row(String rowIndex) {
        int row=Integer.parseInt(rowIndex);
        districtPage.selectReason(testData.get(row).get(8));
    }

    @And("user clicks on the submit button")
    public void user_clicks_on_submit_button() {
        districtPage.clickSubmit();
    }

    @Then("it should display name validation message {string}")
    public void it_should_display_name_validation_message(String expectedMessage) {
        Alert alert=driver.switchTo().alert();
        String actualMessage=alert.getText();
        Assert.assertEquals(actualMessage, expectedMessage);
        alert.accept();
    }

    
    @Given("user is on the district pass page")
    public void user_is_on_the_district_pass_page() {
        driver=Hooks.driver;
        driver.manage().window().maximize();
        districtPage=new DistrictPassPage(driver);
        districtPage.navigateToPage();
    }

    @When("user enters name {string}")
    public void user_enters_name(String name) {
        districtPage.enterName(name);
    }

    @When("user enters email {string}")
    public void user_enters_email(String email) {
        districtPage.enterEmail(email);
    }

    @When("user enters mobile numbers {string}, {string}, {string}")
    public void user_enters_mobile_numbers(String mob1, String mob2, String mob3) {
        districtPage.enterMobile1(mob1);
        districtPage.enterMobile2(mob2);
        districtPage.enterMobile3(mob3);
    }

    @When("user selects district {string}")
    public void user_selects_district(String district) {
        districtPage.selectDistrict(district);
    }

    @When("selects gender {string}")
    public void user_selects_gender(String gender) {
        districtPage.selectGender(gender);
    }

    @When("user enters Aadhaar number {string}")
    public void user_enters_aadhaar_number(String aadhaar) {
        districtPage.enterAadhaar(aadhaar);
    }

    @When("user selects reason {string}")
    public void user_selects_reason(String reason) {
        districtPage.selectReason(reason);
    }

    @Then("validation message for Aadhaar should appear")
    public void validation_message_for_aadhaar_should_appear() {
        Alert alert=driver.switchTo().alert();
        String alertText=alert.getText();
        Assert.assertTrue(alertText.toLowerCase().contains("aadhaar")||alertText.contains("12"),
                "Expected Aadhaar validation alert, but got: "+alertText);
        alert.accept();
    }

    

    @When("user selects gender {string}")
    public void user_selects_gender_directly(String gender) {
        districtPage.selectGender(gender);
    }

    @Then("only {string} gender option should be selected")
    public void only_gender_option_should_be_selected(String expectedGender) {
        boolean isMale=districtPage.isGenderMaleSelected();
        boolean isFemale=districtPage.isGenderFemaleSelected();
        boolean isOthers=districtPage.isGenderOthersSelected();

        switch (expectedGender.toLowerCase()) {
            case "male":
                Assert.assertTrue(isMale,"Male should be selected");
                Assert.assertFalse(isFemale);
                Assert.assertFalse(isOthers);
                break;
            case "female":
                Assert.assertTrue(isFemale,"Female should be selected");
                Assert.assertFalse(isMale);
                Assert.assertFalse(isOthers);
                break;
            case "others":
                Assert.assertTrue(isOthers,"Others should be selected");
                Assert.assertFalse(isMale);
                Assert.assertFalse(isFemale);
                break;
            default:
                throw new AssertionError("Invalid gender: "+ expectedGender);
        }
    }
}
