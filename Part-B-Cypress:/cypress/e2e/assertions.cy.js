describe("SauceDemo - Assertion practice", () => {
  // beforeEach hook requirement: runs cy.visit()/login before every test
  // in this file so it is not repeated in each test individually.
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  it("Assertion 1: the cart icon is visible (be.visible)", () => {
    cy.get(".shopping_cart_link").should("be.visible");
  });

  it("Assertion 2: the page title has the exact text (have.text)", () => {
    cy.get(".title").should("have.text", "Products");
  });

  it("Assertion 3: the sort dropdown has the expected default attribute (have.attr)", () => {
    cy.get("[data-test='product-sort-container']").should('have.value', 'az');
  });

  it("Negative assertion: no error banner exists after a successful login (not.exist)", () => {
    cy.get("[data-test='error']").should("not.exist");
  });
});
