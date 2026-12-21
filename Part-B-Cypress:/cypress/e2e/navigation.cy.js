describe("SauceDemo - Navigation", () => {
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  it("Navigation Test 1: opening a product shows its matching title", () => {
    cy.contains(".inventory_item_name", "Sauce Labs Backpack").click();

    cy.url().should("include", "inventory-item.html");
    cy.get(".inventory_details_name").should("have.text", "Sauce Labs Backpack");
  });

  it("Navigation Test 2: visiting the products page then the cart page", () => {
    cy.get(".title").should("have.text", "Products");
    cy.url().should("include", "/inventory.html");

    cy.get(".shopping_cart_link").click();

    cy.get(".title").should("have.text", "Your Cart");
    cy.url().should("include", "/cart.html");
  });
});
