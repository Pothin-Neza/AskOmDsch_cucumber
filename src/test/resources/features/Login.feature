@login
Feature: User Login
  As a returning customer
  I want to log in to my AskOmDch account
  So that I can access my orders and account info

  Scenario Outline: Login with different credentials
    Given I am on the login page
    When I enter username "<username>" and password "<password>"
    And I click "Login"
    Then I should see "<message>"

    Examples:
      | username  | password      | message                       |
      | pothin   | Crigabe70##   | Hello pothin (not pothin? Log out)|

