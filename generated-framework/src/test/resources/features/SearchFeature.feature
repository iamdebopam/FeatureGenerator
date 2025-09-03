Feature: SearchFeature
  Scenario: Valid Search Scenario
    Given the user opens the browser
    And the user navigates to "http://example.com"
    When the user performs "type" on "//input[@id='searchBox']" with "test query"
    And the user performs "click" on "//button[@id='searchButton']"
    Then the result should contain "test query" for "//div[@id='searchResults']"