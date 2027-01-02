package assignment2;

public class Drink extends MenuItem {
    private final int volumeMl;

    public Drink(String name, int basePrice, int calories, int proteinGrams, Supplier supplier, int volumeMl) {
        super(name, basePrice, calories, proteinGrams, supplier);
        if (volumeMl <= 0) {
            throw new IllegalArgumentException("Volume must be positive");
        }
        this.volumeMl = volumeMl;
    }

    public boolean isLarge() {
        return volumeMl >= 500;
    }

    @Override
    public long calculatePrice() {
        if (isLarge()) {
            return priceWithExtra(100);
        }
        return super.calculatePrice();
    }

    @Override
    public int preparationMinutes() {
        if (isLarge()) {
            return super.preparationMinutes() + 1;
        }
        return super.preparationMinutes();
    }

    @Override
    public String toString() {
        return super.toString() + " | Drink, " + volumeMl + " ml";
    }
}