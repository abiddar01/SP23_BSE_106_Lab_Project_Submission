describe("SauceDemo - Checkout form", () => {
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  it("Form Test 1: completing checkout shows the confirmation message", () => {
    cy.get(".inventory_item").first().within(() => {
      cy.get("button").click(); // "Add to cart"
    });

    cy.get(".shopping_cart_link").click();
    cy.get("[data-test='checkout']").click();

    cy.get("#first-name").type("Ali");
    cy.get("#last-name").type("Raza");
    cy.get("#postal-code").type("54000");
    cy.get("[data-test='continue']").click();

    cy.get("[data-test='finish']").click();

    cy.get(".complete-header").should("have.text", "Thank you for your order!");
  });
});
