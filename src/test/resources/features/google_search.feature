Feature: Google search

  Scenario: Search for Ganapati images
    Given I open Google
    When I search for "ganapatiimages"
    Then Google search results should be displayed