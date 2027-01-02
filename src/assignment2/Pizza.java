package assignment2;

public class Pizza extends MenuItem {
    private final int extraToppings;

    public Pizza(String name, int basePrice, int calories, int proteinGrams, Supplier supplier, int extraToppings) {
        super(name, basePrice, calories, proteinGrams, supplier);
        if (extraToppings < 0) {
            throw new IllegalArgumentException("Extra toppings cannot be negative");
        }
        this.extraToppings = extraToppings;
    }

    public long toppingCost() {
        return extraToppings * 150L;
    }

    @Override
    public long calculatePrice() {
        return priceWithExtra(toppingCost());
    }

    @Override
    public int preparationMinutes() {
        return super.preparationMinutes() + 10;
    }

    @Override
    public String toString() {
        return super.toString() + " | Pizza, extra toppings = " + extraToppings;
    }
}
