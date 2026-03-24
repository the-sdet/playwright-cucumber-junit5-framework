#Author: Pabitra Swain (pabitra.swain.work@gmail.com)
@homepage
Feature: Test Login Swag Labs

  Scenario: Login Flow
    Then Logo is displayed

  Scenario: Login as Standard User
    Then User logs into the system with user name "standard_user" and password "secret_sauce"
    Then User is logged in and lands on Homepage
    And Gets the list of Inventory displayed