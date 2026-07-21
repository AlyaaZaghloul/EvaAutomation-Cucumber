Feature: Login

  Scenario: Successful Login
    Given User is on Login Page
    When User logs in with valid credentials
    Then User should be redirected to Products Page