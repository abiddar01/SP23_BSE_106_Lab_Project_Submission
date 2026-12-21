# SauceDemo Cypress Tests - CSE482 Part B

End-to-end tests against the public demo site **https://www.saucedemo.com**
(a login + shopping app, suggested as the beginner-friendly practice site).

## Setup
```bash
npm install          # installs Cypress from package.json
```

## Running the tests
```bash
npx cypress open      # interactive runner - pick a spec and watch it run in a real browser
npx cypress run        # headless run of every spec, prints a pass/fail summary to the terminal
```
Take your "tests passing" screenshot from either the `cypress open` browser window
or the `cypress run` terminal summary.

## Folder structure
```
cypress/
  e2e/
    login.cy.js            Task 1 - Login Test 1, 2, 3
    navigation.cy.js        Task 1 - Navigation Test 1, 2
    checkout-form.cy.js     Task 1 - Form Test 1
    assertions.cy.js        Task 2 - be.visible / have.text / have.attr / not.exist
    aliases.cy.js           Task 2 - .as() / cy.get('@alias')
    extra-practice.cy.js    Bonus Tasks 
  support/
    commands.js             Task 2 - custom cy.login() command
    e2e.js                  loads commands.js before every spec
cypress.config.js
package.json
```

## What Task 2 covers
- **Assertion practice** (`assertions.cy.js`): three tests, each targeting a
  different element, using `be.visible`, `have.text` and `have.attr`.
- **Negative assertion** (`assertions.cy.js`): confirms the error banner
  `[data-test='error']` does **not** exist after a successful login.
- **Alias practice** (`aliases.cy.js`): saves the Backpack product row with
  `.as('backpackRow')` and reuses `cy.get('@backpackRow')` twice later in the
  same test.
- **Custom command** (`support/commands.js`): `cy.login(username, password)`
  replaces the repeated visit/type/click lines; used in every Task 2 spec.
- **beforeEach hook**: both `assertions.cy.js` and `aliases.cy.js` log in via
  `beforeEach()` so each `it()` starts from a logged-in state automatically.

## One thing I found difficult
One challenge I faced during Cypress testing was selecting the correct elements and handling dropdown assertions. Initially, one of my tests failed because I used have.attr to check the selected value of a dropdown. After investigating the issue, I learned that Cypress provides have.value for checking the current selected value. I updated the assertion and executed the tests again to verify the result. This helped me understand Cypress assertions, element selection, and automatic retry behavior.
