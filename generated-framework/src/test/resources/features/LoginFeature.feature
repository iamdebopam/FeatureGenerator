Feature: LoginFeature
  Scenario: Valid Login Scenario
    Given the user opens the browser
    And the user navigates to "http://example.com"
    When the user performs "type" on "//input[@id='username']" with "testuser"
    And the user performs "type" on "//input[@id='password']" with "password123"
    And the user performs "click" on "//button[@id='login']"
    Then the result should be "Welcome, testuser" for "//div[@id='welcomeMessage']"