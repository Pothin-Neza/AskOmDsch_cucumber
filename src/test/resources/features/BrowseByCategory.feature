
  Feature: Browse By Category

    As a customer
    I want to browse by category
    so that I can easily find the product of my choice

    Scenario Outline: : Choose a category
      Given I am on the homepage of the application
      When I click the shop now button
      And I select the "<Category>"
      Then I should get the products matching the category

      Examples:
        |Category|
        |Accessories|
        |Men|
        |Women|

