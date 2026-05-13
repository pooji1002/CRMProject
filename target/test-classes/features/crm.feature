Feature: FreeCRM Application End to End Flow

Background:
    Given User launches the browser
    And User navigates to FreeCRM
    When User logs in with username and password
    Then User should be redirected to HomePage

Scenario: Add Contacts
    Given contacts page
    When User adds a new contacts
    Then contact should be created successfully
    And User logs out from the application

Scenario: Add Companies
    Given companies page
    When User adds a new companies
    Then companies should be created successfully
    And User logs out from the application

Scenario: Add Deals
    Given deals page
    When User adds a new deals
    Then deals should be created successfully
    And User logs out from the application