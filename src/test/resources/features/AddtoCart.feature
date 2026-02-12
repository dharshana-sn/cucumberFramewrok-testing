@cart
Feature: Add to Cart Functionality
  As a logged-in user
  I want to add products to cart
  So that I can purchase them

  Background:
    Given I am logged in as "standard_user"

  @smoke
  Scenario: Add first product to cart
    When I click the first add to cart button
    Then cart badge should show 1 item
    And the first product should be in cart
