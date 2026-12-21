
describe('Extra Practice Tests', () => {

    beforeEach(() => {
      cy.login('standard_user', 'secret_sauce');
    });
  
    // 1. Visibility test
    it('should verify Add to Cart button is visible', () => {
  
      cy.get('[data-test="add-to-cart-sauce-labs-backpack"]')
        .should('be.visible');
  
    });
  
    // 2. Dropdown select test
    it('should sort products from Z to A', () => {
  
      cy.get('.inventory_item_name')
        .first()
        .invoke('text')
        .then((before) => {
  
          cy.get('[data-test="product_sort_container"]')
            .select('za');
  
          cy.get('.inventory_item_name')
            .first()
            .invoke('text')
            .should('not.eq', before);
  
        });
  
    });
  
    // 3. Logout test
    it('should logout successfully', () => {
  
      cy.get('#react-burger-menu-btn').click();
  
      cy.get('#logout_sidebar_link')
        .should('be.visible')
        .click();
  
      cy.get('#login-button')
        .should('be.visible');
  
      cy.url().should('eq', 'https://www.saucedemo.com/');
  
    });
  
    // 4. Screenshot test
    it('should capture inventory page screenshot', () => {
  
      cy.url().should('include', '/inventory.html');
  
      cy.get('.inventory_list')
        .should('be.visible');
  
      cy.screenshot('inventory-page-evidence');
  
    });
  
    // 6. cy.contains() test
    it('should add a product using cy.contains()', () => {
  
      cy.contains(
        '.inventory_item_name',
        'Sauce Labs Backpack'
      )
        .parents('.inventory_item')
        .within(() => {
  
          cy.contains('button', 'Add to cart')
            .click();
  
        });
  
      cy.get('.shopping_cart_badge')
        .should('have.text', '1');
  
    });
  
  });
  