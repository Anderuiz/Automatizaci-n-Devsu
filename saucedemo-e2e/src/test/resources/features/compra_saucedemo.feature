@compra_exitosa
Feature: Purchase flow on SauceDemo
  As a registered user on SauceDemo
  I want to complete a full purchase flow
  So that the product acquisition process works correctly

  Background:
    Given the user navigates to SauceDemo

  @smoke @regresion
  Scenario: Successful purchase with two products
    Given the user logs in with username "standard_user" and password "secret_sauce"
    When the user adds product "Sauce Labs Backpack" to the cart
    And the user adds product "Sauce Labs Bike Light" to the cart
    And the user views the shopping cart
    And the user proceeds to checkout
    And the user fills the form with first name "Juan", last name "Perez" and postal code "11001"
    And the user finishes the purchase
    Then the user should see the confirmation message "Thank you for your order!"
