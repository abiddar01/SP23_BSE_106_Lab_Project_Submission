package stepdefs;

import shop.Cart;

/**
 * Shared state for one scenario. cucumber-picocontainer creates exactly one
 * instance of this per scenario and injects it into every step-definition
 * class that asks for it in its constructor, so CartSteps and Hooks always
 * see the same Cart and the same lastException.
 */
public class World {
    public Cart cart;
    public Exception lastException;
}
