@Module1 
Feature: Virus Test Form – UI Validation

  Background:
    Given Start chrome for virus test
    And navigate to virus test page

    @Negative @Validation @Regression
  Scenario: Validate both age groups not selected together
    When user selects "Yes" for age above 60
    And user selects "Yes" for age below 10
    And user selects "Family" as living situation
    And selects "Yes" for contact with confirmed cases
    And user selects symptom as "Persistent cough"
    And click on submit button
    Then it should display error message for invalid age selection

	@UI @Smoke
  Scenario: Validate Living Situation dropdown functionality
    When user clicks on Living Situation dropdown
    And user selects "Family" from the dropdown
    Then it should display selected option "Family"
    
    
	@UI @Regression
  Scenario: Verify contact with confirmed cases radio button functionality
    When user selects "Yes" for contact with confirmed cases
    And user selects "No" for contact with confirmed cases
    Then only "No" should remain selected for contact with confirmed cases

  @UI @Smoke
  Scenario: Verify Symptoms checkboxes functionality (multi-selection)
    When user selects "Feeling tired or week" symptom
    And user selects "Persistent cough" symptom
    And user deselects "Feeling tired or week" symptom
    Then only "Persistent cough" symptom should be selected
