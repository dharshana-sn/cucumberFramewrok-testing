@search
Feature: Product Search/Filter Functionality
  As a logged-in user
  I want to filter products
  So that I can find specific items

  Background:
    Given I am logged into Swag Labs as "standard_user"

  @smoke
  Scenario: Filter products by name keyword
    When I filter products by "Backpack"
    Then I should see at least 1 product with "Backpack"
    And I should see "Sauce Labs Backpack" in the results

  @smoke
  Scenario: Filter with partial product name
    When I filter products by "Bike"
    Then I should see at least 1 product with "Bike"
    And I should see "Sauce Labs Bike Light" in the results

  @smoke
  Scenario: Filter for specific product
    When I filter products by "Sauce Labs Bolt T-Shirt"
    Then I should see exactly 1 search result
    And I should see "Sauce Labs Bolt T-Shirt" in the results

  @regression
  Scenario: Filter returns products for invalid keyword
    When I filter products by "NonexistentProduct"
    Then I should see search results containing "NonexistentProduct"


  @smoke
  Scenario: Clear filter results
    When I filter products by "Jacket"
    Then I should see at least 1 product with "Jacket"
    When I clear the filter
    Then I should see all products displayed
    And I should see at least 6 products