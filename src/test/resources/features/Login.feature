@login
Feature: Login Functionality
  As a user
  I want to login to the application
  So that I can access my account

  Background:
    Given I am on the login page

  @smoke
  Scenario: Successful login with valid credentials
    When I enter username "standard_user" and password "secret_sauce"
    And I click login button
    Then I should be logged in successfully
#
#  @smoke
#  Scenario Outline: Login with different user types
#    When I enter username "<username>" and password "<password>"
#    And I click login button
#    Then I should see "<expected_result>"
#
#    Examples: Valid users
#      | username                   | password      | expected_result               |
#      | standard_user              | secret_sauce  | logged in successfully        |
#      | problem_user               | secret_sauce  | logged in successfully        |
#      | performance_glitch_user    | secret_sauce  | logged in successfully        |
#
#    Examples: Invalid users
#      | username          | password       | expected_result                                                   |
#      | invalid_user      | secret_sauce   |  Epic sadface: Username and password do not match any user in this service |
#      | standard_user     | wrong_password |  Epic sadface: Username and password do not match any user in this service |
#      | locked_out_user   | secret_sauce   |  Epic sadface: Sorry, this user has been locked out.                       |
#
#  @smoke
#  Scenario Outline: Login with empty credentials
#    When I enter username "<username>" and password "<password>"
#    And I click login button
#    Then I should see "<expected_message>"
#
#    Examples:
#      | username | password | expected_message             |
#      |        | test   | Epic sadface: Username is required|
#      | test   |        | Epic sadface: Password is required |
#      |        |        | Epic sadface: Username is required |