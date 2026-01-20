
Feature: Scroll To Product, navigate to its details and add to cart

  Scenario Outline: Scroll to a specific product, navigate to its details page and add it to the cart

    Given I am on the homepage of the application
    When I scroll to the product "<ProductName>"
    And I click on the product "<ProductName>" to view its details
    And I add the product to the cart
    Then I should see the confirmation message that the product has been added to the cart

    Examples:

      |ProductName     |
      |Blue Shoes      |
      |Anchor Bracelet |


