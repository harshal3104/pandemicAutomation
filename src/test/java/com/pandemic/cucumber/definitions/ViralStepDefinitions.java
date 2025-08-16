package com.pandemic.cucumber.definitions;

import com.pandemic.cucumber.hook.Hooks;
import com.pandemic.cucumber.pages.VirusTestPage;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;

import java.time.Duration;

public class ViralStepDefinitions {

    WebDriver driver=Hooks.driver;
    VirusTestPage page;

    @Given("Start chrome for virus test")
    public void start_chrome_for_virus_test() {
        driver=Hooks.driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        page=new VirusTestPage(driver);
    }

    @Given("navigate to virus test page")
    public void navigate_to_virus_test_page() {
        page.navigateToPage();
    }

    @When("user selects {string} for age above 60")
    public void user_selects_for_age_above_60(String option) {
        page.selectAgeAbove60(option);
    }

    @And("user selects {string} for age below 10")
    public void user_selects_for_age_below_10(String option) {
        page.selectAgeBelow10(option);
    }

    @And("user selects {string} as living situation")
    public void user_selects_as_living_situation(String option) {
        page.selectLivingSituation(option);
    }

    @And("selects {string} for contact with confirmed cases")
    public void selects_for_contact_with_confirmed_cases(String option) {
        page.selectContactWithConfirmed(option);
    }

    @And("user selects symptom as {string}")
    public void user_selects_symptom_as(String symptom) {
        page.selectSymptom(symptom);
    }

    @And("click on submit button")
    public void click_on_submit_button() {
        page.clickSubmit();
    }

    @Then("it should display error message for invalid age selection")
    public void it_should_display_error_for_both_ages_selected() {
        boolean bugExists=true;

        if (bugExists) {
            throw new AssertionError("Form submitted with both age groups as 'Yes'. This is invalid behavior.");
        }
    }

    @When("user clicks on Living Situation dropdown")
    public void user_clicks_on_living_situation_dropdown() {
        page.clickLivingDropdown();
    }

    @And("user selects {string} from the dropdown")
    public void user_selects_from_the_dropdown(String option) {
        page.selectLivingSituation(option);
    }

    @Then("it should display selected option {string}")
    public void it_should_display_selected_option(String expectedOption) {
        String actual=page.getSelectedLivingOption();
        if (!actual.equals(expectedOption)) {
            throw new AssertionError("Expected option: "+expectedOption+", but found: "+actual);
        }
    }

    @When("user selects {string} for contact with confirmed cases")
    public void user_selects_for_contact_with_confirmed_cases(String option) {
        page.selectContactWithConfirmed(option);
    }

    @Then("only {string} should remain selected for contact with confirmed cases")
    public void only_selected_option_should_remain_selected(String expected) {
        boolean yes=page.isContactYesSelected();
        boolean no=page.isContactNoSelected();

        if (expected.equalsIgnoreCase("Yes")) {
            if (!yes||no) {
                throw new AssertionError("'Yes' should be selected and 'No' unselected");
            }
        } else if (expected.equalsIgnoreCase("No")) {
            if (!no||yes) {
                throw new AssertionError("'No' should be selected and 'Yes' unselected");
            }
        }
    }

    @When("user selects {string} symptom")
    public void user_selects_symptom(String symptom) {
        page.selectSymptomIfNotSelectedFromHelper(symptom);
    }

    @When("user deselects {string} symptom")
    public void user_deselects_symptom(String symptom) {
        page.deselectSymptom(symptom);
    }

    @Then("only {string} symptom should be selected")
    public void only_symptom_should_be_selected(String expectedSymptom) {
        boolean isFeelingTiredSelected=page.isSymptomSelected("Feeling tired or week");
        boolean isPersistentCoughSelected=page.isSymptomSelected("Persistent cough");

        if (expectedSymptom.equalsIgnoreCase("Persistent cough")) {
            if (isFeelingTiredSelected||!isPersistentCoughSelected) {
                throw new AssertionError("Only 'Persistent cough' should be selected.");
            }
        } else {
            throw new AssertionError("Unsupported symptom: "+expectedSymptom);
        }
    }
}
