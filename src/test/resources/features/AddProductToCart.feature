@cart
Feature: Add Product to Cart
  As a customer
  I want to add products to my cart
  So that I can purchase them later

  Scenario Outline: Add products to cart
    Given I am viewing the product "<product>" on the homepage
    When I click the "Add to Cart" button
    Then "<product>" should be added to my cart

    Examples:
      | product      |
      | Denim Blue Jeans   |

