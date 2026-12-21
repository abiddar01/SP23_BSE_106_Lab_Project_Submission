package stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CartSteps {

    private final World world;

    // Constructor injection via cucumber-picocontainer - same World as Hooks.
    public CartSteps(World world) {
        this.world = world;
    }

    // ---- Custom Cucumber Expression parameter type (Task 2C) ----
    // Matches a dollar amount such as $2.00 and hands back a Double.
    @ParameterType("\\$\\d+(?:\\.\\d{1,2})?")
    public Double money(String value) {
        return Double.parseDouble(value.replace("$", ""));
    }

    // ---- Background ----
    @Given("an empty cart")
    public void anEmptyCart() {
        // Hooks' @Before already gives us a fresh cart; this step just
        // documents the precondition in business language.
        assertEquals(0.0, world.cart.getSubtotal(), 0.001);
    }

    // ---- Adding / removing items (happy path) ----
    @Given("the customer has added {int} {string} to the cart")
    @When("the customer adds {int} {string} to the cart")
    public void theCustomerAddsToTheCart(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @When("the customer removes {string} from the cart")
    public void theCustomerRemoves(String item) {
        world.cart.removeItem(item);
    }

    @When("the customer applies the discount code {string}")
    public void theCustomerAppliesTheDiscountCode(String code) {
        try {
            world.cart.applyDiscountCode(code);
            world.lastException = null;
        } catch (IllegalArgumentException e) {
            world.lastException = e;
        }
    }

    // ---- Data Table step (Task 2B) ----
    @When("the customer adds these items:")
    public void theCustomerAddsTheseItems(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            world.cart.addItem(row.get("item"), Integer.parseInt(row.get("quantity")));
        }
    }

    // ---- Negative / error paths (Task 1E & 2G) ----
    @When("the customer tries to add {int} {string} to the cart")
    public void theCustomerTriesToAdd(int quantity, String item) {
        try {
            world.cart.addItem(item, quantity);
            world.lastException = null;
        } catch (IllegalArgumentException e) {
            world.lastException = e;
        }
    }

    @Then("the cart should show the error {string}")
    public void theCartShouldShowTheError(String message) {
        assertNotNull(world.lastException, "Expected an error but none was thrown");
        assertEquals(message, world.lastException.getMessage());
    }

    // ---- Assertions using the custom {money} parameter type ----
    @Then("the subtotal should be {money}")
    public void theSubtotalShouldBe(Double expected) {
        assertEquals(expected, world.cart.getSubtotal(), 0.001);
    }

    @Then("the shipping cost should be {money}")
    public void theShippingCostShouldBe(Double expected) {
        assertEquals(expected, world.cart.getShippingCost(), 0.001);
    }

    @Then("the cart should contain {int} {string}")
    public void theCartShouldContain(int quantity, String item) {
        assertEquals(quantity, world.cart.getQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String item) {
        assertFalse(world.cart.contains(item));
    }

    // ---- Scenario Outline steps (Task 2A), using {string} so the "ERROR" /
    // "n/a" sentinel values used for the invalid-code row can flow through. ----
    @Given("the customer has added {string} to the cart")
    public void theCustomerHasAddedCombinationToCart(String itemList) {
        // itemList looks like "1 Backpack,2 Notebook" - comma separated
        // "qty Name" pairs, which lets the Examples table describe any
        // combination of catalogue items needed to hit a target subtotal.
        for (String part : itemList.split(",")) {
            String[] tokens = part.trim().split(" ", 2);
            world.cart.addItem(tokens[1], Integer.parseInt(tokens[0]));
        }
    }

    @Then("the discounted subtotal should be {string}")
    public void theDiscountedSubtotalShouldBe(String value) {
        if ("ERROR".equals(value)) {
            assertNotNull(world.lastException, "Expected the discount code to be rejected");
            assertEquals("Invalid code", world.lastException.getMessage());
            return;
        }
        double expected = Double.parseDouble(value.replace("$", ""));
        assertEquals(expected, world.cart.getDiscountedSubtotal(), 0.001);
    }

    @Then("the shipping cost should be {string}")
    public void theShippingCostShouldBeOutline(String value) {
        if ("n/a".equals(value)) {
            return; // the code itself was invalid, so shipping was never computed
        }
        double expected = Double.parseDouble(value.replace("$", ""));
        assertEquals(expected, world.cart.getShippingCost(), 0.001);
    }
}
