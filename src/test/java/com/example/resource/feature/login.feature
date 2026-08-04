Feature: User login and logout
  As a registered user
  I want to log in to the application
  So that I can access the home page and log out

  Scenario: Successful login and logout
    Given the user is on the login page
    When the user enters the registered email and password
    And the user clicks the login button
    Then the user should be on the home page
    And the logout link should be displayed
    When the user clicks the logout link
    Then the user should be redirected to the login page

  Scenario: Invalid credentials show an error message
    Given the user is on the login page
    When the user enters the email "wrong@example.com" and password "wrongpass"
    And the user clicks the login button
    Then an error message should be displayed

  Scenario: Empty credentials show validation message
    Given the user is on the login page
    When the user enters the email "" and password ""
    And the user clicks the login button
    Then a validation message should be displayed
