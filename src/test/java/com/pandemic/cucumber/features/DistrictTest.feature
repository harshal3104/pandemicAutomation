@Regression
Feature: District Pass Form - Validation Checks

  Background:
    Given Start chrome for district test
    And navigate to district pass page

 @Negative  @Validation
  Scenario: Submit with invalid name using Excel
  Given Start chrome for district test
  And navigate to district pass page
  When user enters invalid name from excel row "0"
  And user enters valid email from excel row "0"
  And user enters valid mobile1, mobile2, mobile3 from excel row "0"
  And user selects district from excel row "0"
  And user selects gender from excel row "0"
  And user enters valid Aadhaar number from excel row "0"
  And user selects reason from excel row "0"
  And user clicks on the submit button
  Then it should display name validation message "Please enter valid name"

@Negative  @Validation
 Scenario Outline: Submit district pass form with Aadhaar less than 12 digits
    Given user is on the district pass page
    When user enters name "<name>"
    And user enters email "<email>"
    And user enters mobile numbers "<mobile1>", "<mobile2>", "<mobile3>"
    And user selects district "<district>"
    And selects gender "<gender>"
    And user enters Aadhaar number "<aadhaar>"
    And user selects reason "<reason>"
    And user clicks on the submit button
    Then validation message for Aadhaar should appear

  Examples:
    | name   | email             | mobile1 | mobile2 | mobile3  | district | gender | aadhaar   | reason    |
    | Harshal  | harshal@example.com | 987     | 876     | 7654     | Chennai  | Female   | 123456789 | Exams   |
   
    @UI @Smoke 
  Scenario: Validate that the gender radio buttons function correctly
  When user selects gender "Male"
  Then only "Male" gender option should be selected