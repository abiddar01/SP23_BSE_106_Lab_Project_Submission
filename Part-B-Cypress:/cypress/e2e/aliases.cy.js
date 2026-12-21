describe("SauceDemo - Alias practice", () => {
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  it("saves an element as an alias and reuses it later in the same test", () => {
    // Save the product row as an alias ...
    cy.contains(".inventory_item", "Sauce Labs Backpack").as("backpackRow");

    // ... then use the alias twice later in the test.
    cy.get("@backpackRow").find("button").click();
    cy.get("@backpackRow").find("button").should("have.text", "Remove");
    cy.get(".shopping_cart_badge").should("have.text", "1");
  });
});
