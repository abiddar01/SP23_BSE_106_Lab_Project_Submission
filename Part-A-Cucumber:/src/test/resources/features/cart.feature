
Feature: Shopping Cart
  As a customer
  I want to add items, apply discount codes and see shipping costs
  So that I know exactly what my order will cost before I pay

  Background:
    Given an empty cart

  Rule: Customers can manage cart items and quantities

    @smoke
    Scenario: Add one item to the cart
      When the customer adds 1 "Pen" to the cart
      Then the cart should contain 1 "Pen"
      And the subtotal should be $2.00

    @smoke
    Scenario: Adding the same item twice increases its quantity
      Given the customer has added 2 "Notebook" to the cart
      When the customer adds 1 "Notebook" to the cart
      Then the cart should contain 3 "Notebook"

    @regression
    Scenario: Remove an item from the cart
      Given the customer has added 1 "Backpack" to the cart
      When the customer removes "Backpack" from the cart
      Then the cart should contain 0 "Backpack"

    @regression
    Scenario: An empty cart has a subtotal of $0
      Then the subtotal should be $0.00

    @regression
    Scenario: Subtotal of a mix of items
      When the customer adds these items:
        | item       | quantity |
        | Pen        | 2        |
        | Notebook   | 1        |
        | Headphones | 1        |
      Then the subtotal should be $69.00

  Rule: Shipping costs depend on the cart subtotal

    @regression
    Scenario: Shipping is charged below the free-shipping threshold
      When the customer adds 1 "Notebook" to the cart
      Then the shipping cost should be $5.00

    @regression
    Scenario: Shipping is free at the $50 threshold
      Given the customer has added 1 "Backpack" to the cart
      When the customer adds 1 "Notebook" to the cart
      And the customer adds 2 "Notebook" to the cart
      Then the shipping cost should be $0.00

  Rule: Invalid cart operations must be rejected

    @negative
    Scenario: Quantity below the minimum is refused
      When the customer tries to add 0 "Pen" to the cart
      Then the cart should show the error "Quantity must be at least 1"
      But the cart should contain 0 "Pen"

    @negative
    Scenario: An eleventh unit of the same item is refused
      Given the customer has added 10 "Pen" to the cart
      When the customer tries to add 1 "Pen" to the cart
      Then the cart should show the error "Cannot have more than 10 Pen in the cart"
      But the cart should contain 10 "Pen"

    @negative
    Scenario: A removed item must not appear in the cart afterwards
      Given the customer has added 1 "Backpack" to the cart
      When the customer removes "Backpack" from the cart
      Then the cart should not contain "Backpack"

  Rule: Discount codes determine the final subtotal and shipping cost

    @regression
    Scenario Outline: Discount codes and the $50 free-shipping boundary
      Given the customer has added "<items>" to the cart
      When the customer applies the discount code "<code>"
      Then the discounted subtotal should be "<discounted>"
      And the shipping cost should be "<shipping>"

      Examples:
        | items                         | code    | discounted | shipping |
        | 1 Backpack,2 Notebook         | SAVE10  | $45.00     | $5.00    |
        | 2 Pen,7 Notebook,1 Headphones | SAVE20  | $99.00     | $0.00    |
        | 1 Backpack,1 Headphones      | SAVE20  | $80.00     | $0.00    |
        | 1 Backpack                   | SAVE10  | $36.00     | $5.00    |
        | 1 Headphones                 | SAVE10  | $54.00     | $0.00    |
        | 1 Pen                        | WRONG5  | ERROR      | n/a      |
