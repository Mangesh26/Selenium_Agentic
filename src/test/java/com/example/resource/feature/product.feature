Feature: Product page validation
  As a user
  I want to view products and product details
  So that I can verify the product information on the site

  Scenario: User can open the products page from the home page
    Given the user launches the browser and opens the home page
    When the user clicks the Products button
    Then the user should be navigated to the ALL PRODUCTS page
    And the products list should be visible

  Scenario: User can browse products and open the first product details
    Given the user launches the browser and opens the home page
    When the user clicks the Products button
    Then the user should be navigated to the ALL PRODUCTS page
    And the products list should be visible
    When the user clicks the View Product button for the first product
    Then the user should be landed on the product detail page
    And the product detail information should be visible
