Feature: Shopping page operations

  Scenario: Open cart and continue shopping
    Given login to the shopping website
    When open the cart
    And continue shopping
    Then Check the title of the page is "Let's Shop"

  Scenario: Select a product using global properties
    Given login to the shopping website
    When select the configured purchase item
    Then the product details title should match the purchase item

  Scenario: Select a product using Excel data
    Given open the shopping website
    When select the purchase item from "Testcase2"
    Then the Excel purchase item details should match
