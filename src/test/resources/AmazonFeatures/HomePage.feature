Feature: Homepage functionality
Scenario: verify title of page
Given user is at landing page
Then page title should should contains "Online Shopping"

Scenario: verify cart icon is displaying
Given user is at landing page
Then cart icon should get displayed

Scenario: checkout the deal section
Given user is at landing page
When user clicks on kids deal
Then user should redirect to kids deal page