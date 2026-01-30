@login
Feature: Login

  Scenario Outline: To verify Facebook login.
    Given I load up Facebook <url> page.
    When I input <firstname> firstname.
    And I input <lastname> lastname.
    And I input <email> email.
    And I confirm <email> email.
    And I input <password> password.
    And I select <birthMonth> month.
    And I select <birthDay> day.
    And I select <birthYear> year.
    And I select <gender> gender.
    And I click sign up.
    Then I verify <success> login.

    Examples: 
      | url                       | firstname | lastname | email              | password  | birthMonth | birthDay | birthYear | gender | signUp   | result                                                                                     |
      | "http://www.facebook.com" | "John"    | "Adams"  | "AdamsJ@gmail.com" | "h2451K!" | "December" | "5"       | "1995"    | "Male" | clickBtn | "https://www.facebook.com/confirmemail.php?next=https%3A%2F%2Fwww.facebook.com%2F&__req=b" |
