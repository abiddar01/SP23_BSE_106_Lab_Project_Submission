package shop;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A small in-memory shopping cart used for the CSE482 Cucumber lab.
 * No Spring, database or browser is involved - this is plain Java.
 */
public class Cart {

    /** Fixed catalogue: item name -> unit price. */
    private static final Map<String, Double> CATALOGUE = new LinkedHashMap<>();
    static {
        CATALOGUE.put("Pen", 2.0);
        CATALOGUE.put("Notebook", 5.0);
        CATALOGUE.put("Backpack", 40.0);
        CATALOGUE.put("Headphones", 60.0);
    }

    private static final int MAX_QUANTITY_PER_ITEM = 10;
    private static final double SHIPPING_COST = 5.0;
    private static final double FREE_SHIPPING_THRESHOLD = 50.0;
    private static final double SAVE20_MINIMUM_SUBTOTAL = 100.0;

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String appliedDiscountCode;

    /**
     * Adds a quantity of an item to the cart. Adding an item already present
     * increases its quantity instead of creating a duplicate line.
     *
     * @throws IllegalArgumentException if the item is unknown, the quantity
     *         is below 1, or the resulting quantity would exceed 10.
     */
    public void addItem(String name, int quantity) {
        if (!CATALOGUE.containsKey(name)) {
            throw new IllegalArgumentException("Unknown item: " + name);
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        int updatedQuantity = items.getOrDefault(name, 0) + quantity;
        if (updatedQuantity > MAX_QUANTITY_PER_ITEM) {
            throw new IllegalArgumentException("Cannot have more than 10 " + name + " in the cart");
        }
        items.put(name, updatedQuantity);
    }

    /** Removes an item entirely from the cart, regardless of quantity. */
    public void removeItem(String name) {
        items.remove(name);
    }

    /** @return the quantity of the given item currently in the cart (0 if absent). */
    public int getQuantity(String name) {
        return items.getOrDefault(name, 0);
    }

    /** @return true if the item is present in the cart with quantity &gt; 0. */
    public boolean contains(String name) {
        return getQuantity(name) > 0;
    }

    /** @return the subtotal before any discount, in dollars. */
    public double getSubtotal() {
        double subtotal = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            subtotal += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        return subtotal;
    }

    /**
     * Validates and stores a discount code.
     *
     * @throws IllegalArgumentException with message "Invalid code" if the
     *         code is neither SAVE10 nor SAVE20.
     */
    public void applyDiscountCode(String code) {
        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.appliedDiscountCode = code;
    }

    /**
     * @return the subtotal after applying the stored discount code.
     *         SAVE10 always takes 10% off. SAVE20 takes 20% off only when
     *         the subtotal is $100 or more; below that it has no effect.
     */
    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(appliedDiscountCode)) {
            return subtotal * 0.9;
        }
        if ("SAVE20".equals(appliedDiscountCode) && subtotal >= SAVE20_MINIMUM_SUBTOTAL) {
            return subtotal * 0.8;
        }
        return subtotal;
    }

    /** @return $5 shipping, or $0 when the discounted subtotal is $50 or more. */
    public double getShippingCost() {
        return getDiscountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0.0 : SHIPPING_COST;
    }

    /** @return discounted subtotal plus shipping. */
    public double getTotal() {
        return getDiscountedSubtotal() + getShippingCost();
    }
}
