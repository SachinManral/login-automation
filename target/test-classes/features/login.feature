@login
Feature: SauceDemo Login Automation

  Scenario: Successful login with valid credentials
    Given I am on the login page
    When I log in using username "standard_user" and password "secret_sauce"
    Then I should be redirected to the products page

  Scenario: Unsuccessful login with invalid credentials
    Given I am on the login page
    When I log in using username "standard_user" and password "wrong_password"
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"