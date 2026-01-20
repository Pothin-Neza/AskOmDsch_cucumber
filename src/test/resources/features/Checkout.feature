

Feature: Checkout Process
  As a customer
  I want to complete my purchase
  So that I can receive my items

  Scenario: Navigate to checkout from cart
    Given I have items in my cart
    When I click the "Proceed to checkout"
    Then I should be on the checkout page
    And I should see billing details form