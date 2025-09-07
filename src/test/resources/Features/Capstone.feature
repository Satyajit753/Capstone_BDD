Feature: West Florida AHEC Website Functionalities

  Background:
    Given I open the browser and navigate to "https://www.westfloridaahec.org"
    And I dismiss the cookie popup if present

  Scenario: Search for AEHC
    When I enter "AEHC" in the search bar
    And I click on the search button
    Then I should see relevant search results

  Scenario: Navigate to Tobacco Programs
    When I hover over the Programs menu
    And I click on the Tobacco submenu
    And I click on Quit Tobacco article
    And I go back to the Programs menu
    And I click on Systems Change article
    And I go back to the Programs menu
    And I click on Training article
    And I go back to the Programs menu

  Scenario: Register through My Account
    When I hover over the My Account menu
    And I click on Register
    And I enter "Satyajit" as the username
    And I enter "satyajit@gmail.com" as the email
    And I enter "Satyajit@963" as the password
    Then I should manually complete the CAPTCHA
