Feature: User registration on uTest
  As a Comercial Card customer
  I want to complete the registration form divided into several sections
  So that I can validate successful user registration

  Scenario Outline: Fill out the registration form with valid data
    Given the user is on the uTest landing page
    When he navigates to the registration form
    And he completes the Tell us about yourself section with:
      | birthMonth | <birthMonth> |
      | birthDay   | <birthDay>   |
      | birthYear  | <birthYear>  |
    And he completes the Add your address section with:
    And he completes the Tell us about your devices section
    And he completes the Last step section with:
      | password | <password> |
    Then he should see the confirmation message
      | confirmationMessage|<confirmationMessage>|

    Examples:
      | birthMonth | birthDay | birthYear | password    | confirmationMessage|
      | January    | 3        | 2005      | Juanda1234! |no-reply@applauseplatform.com|