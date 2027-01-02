package assignment2;

public class StuffedCrustPizza extends Pizza {
    public StuffedCrustPizza(String name, int basePrice, int calories, int proteinGrams, Supplier supplier, int extraToppings) {
        super(name, basePrice, calories, proteinGrams, supplier, extraToppings);
    }

    @Override
    public long calculatePrice() {
        return super.calculatePrice() + 400;
    }

    @Override
    public int preparationMinutes() {
        return super.preparationMinutes() + 3;
    }

    @Override
    public String toString() {
        return super.toString() + " | stuffed crust";
    }
}