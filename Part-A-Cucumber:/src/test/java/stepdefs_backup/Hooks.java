package stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import shop.Cart;

public class Hooks {

    private final World world;

    // Constructor injection: picocontainer hands us the same World instance
    // that CartSteps receives for this scenario.
    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void createFreshCart() {
        world.cart = new Cart();
        world.lastException = null;
    }

    @After
    public void cleanUp() {
        world.cart = null;
        world.lastException = null;
    }

    @AfterStep
    public void logFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            String quantities = world.cart == null ? "n/a"
                    : "Pen=" + world.cart.getQuantity("Pen")
                    + ", Notebook=" + world.cart.getQuantity("Notebook")
                    + ", Backpack=" + world.cart.getQuantity("Backpack")
                    + ", Headphones=" + world.cart.getQuantity("Headphones");
            scenario.log("Step failed. Cart state: " + quantities);
        }
    }
}
