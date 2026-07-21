Feature: Add Product To Cart

  Scenario: Successfully add a product to the cart

    Given User is logged in
    When User adds the backpack to the cart
    And User opens the cart
    Then Product should be displayed in the cart