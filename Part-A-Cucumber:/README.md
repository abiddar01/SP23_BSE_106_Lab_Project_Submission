# Shopping Cart - Cucumber BDD Lab (CSE482, Part A)

A small `shop.Cart` class tested with Gherkin + Cucumber 7 + JUnit 5.
No Spring, database or browser is used.

## Requirements
- Java 17+
- Maven 3.8+

## Project layout
```
src/main/java/shop/Cart.java              business logic
src/test/resources/features/cart.feature  Gherkin specification
src/test/java/stepdefs/World.java         shared scenario state (picocontainer)
src/test/java/stepdefs/Hooks.java         @Before / @After / @AfterStep
src/test/java/stepdefs/CartSteps.java     step definitions + custom {money} type
src/test/java/runner/CartRunner.java      JUnit 5 @Suite runner
src/test/resources/junit-platform.properties
```

## Setup
```bash
mvn -version        # confirm Java 17+ and Maven are installed
mvn test             # downloads dependencies and runs all scenarios
```

The first time you run `mvn test` before writing any step definitions,
Cucumber prints an "undefined step" snippet for every step it cannot match -
take your screenshot of that output before implementing `CartSteps.java`.

## Running the full suite
```bash
mvn test
```
This runs every scenario except `@negative` (see `junit-platform.properties`),
and writes an HTML + JSON report to `target/cucumber-report.html` /
`target/cucumber-report.json`.

## Running by tag
```bash
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="@negative"
mvn test -Dcucumber.filter.tags="not @negative"
```

## Notes on design
- `Cart` throws `IllegalArgumentException` with the exact message the
  feature file checks for (`"Quantity must be at least 1"`,
  `"Cannot have more than 10 <Item> in the cart"`, `"Invalid code"`).
- The `World` class is injected by `cucumber-picocontainer` into both
  `CartSteps` and `Hooks`, so they always share the same `Cart` instance
  and the same caught exception for one scenario.
- The custom `{money}` parameter type (in `CartSteps`) parses strings like
  `$54.00` into a `Double`, used in the subtotal/shipping assertions.
