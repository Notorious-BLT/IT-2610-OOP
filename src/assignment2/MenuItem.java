package assignment2;

public class MenuItem {
    private static int nextId = 1;

    private final int id;
    private final String name;
    private final int basePrice;
    private final NutritionInfo nutrition;
    private final Supplier supplier;

    public MenuItem(String name, int basePrice, int calories, int proteinGrams, Supplier supplier) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Item name is required");
        }
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Base price must be positive");
        }
        if (supplier == null) {
            throw new IllegalArgumentException("Supplier is required");
        }

        this.name = name.strip();
        this.basePrice = basePrice;
        this.nutrition = new NutritionInfo(calories, proteinGrams); // owned part
        this.supplier = supplier; // shared object
        this.id = nextId++;
    }

    public int getId() {
        return id;
    }

    public String nutritionLabel() {
        return nutrition.describe();
    }

    public String getSupplierName() {
        return supplier.getName();
    }

    // Subclasses can add a charge without accessing the private base price.
    protected long priceWithExtra(long extraKzt) {
        return basePrice + extraKzt;
    }

    public long calculatePrice() {
        return basePrice;
    }

    public int preparationMinutes() {
        return 2;
    }

    @Override
    public String toString() {
        return "#" + id + " " + name + " | " + calculatePrice() + " KZT";
    }
}
