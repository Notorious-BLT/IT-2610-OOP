package assignment2;

public class MenuItemTest {
    private static int passed = 0;
    private static int total = 0;

    private static void check(String label, boolean condition) {
        total++;
        if (condition) {
            passed++;
            System.out.println("PASS  " + label);
        } else {
            System.out.println("FAIL  " + label);
        }
    }

    public static void main(String[] args) {
        Supplier supplier = new Supplier("City Foods");
        Pizza pizza = new Pizza("Margherita", 1800, 760, 28, supplier, 2);
        Drink drink = new Drink("Iced tea", 400, 90, 0, supplier, 500);
        StuffedCrustPizza stuffed = new StuffedCrustPizza(
                "Veggie", 1800, 920, 34, supplier, 1);

        check("Pizza with two extras costs 2100", pizza.calculatePrice() == 2100);
        check("Pizza takes 12 minutes", pizza.preparationMinutes() == 12);
        check("500 ml is large and costs 500",
                drink.isLarge() && drink.calculatePrice() == 500);
        check("Large drink takes 3 minutes", drink.preparationMinutes() == 3);

        Drink small = new Drink("Iced tea", 400, 90, 0, supplier, 499);
        check("499 ml keeps the base price and time",
                !small.isLarge() && small.calculatePrice() == 400
                        && small.preparationMinutes() == 2);
        Pizza plain = new Pizza("Plain", 1800, 700, 25, supplier, 0);
        check("Zero extras add no charge",
                plain.toppingCost() == 0 && plain.calculatePrice() == 1800);

        MenuItem item = stuffed;
        check("Stuffed pizza costs 2350 via MenuItem", item.calculatePrice() == 2350);
        check("Stuffed pizza takes 15 minutes", stuffed.preparationMinutes() == 15);
        check("Stuffed pizza inherits nutritionLabel",
                stuffed.nutritionLabel().equals("920 kcal, 34 g protein"));
        check("IDs advance across all three types",
                drink.getId() == pizza.getId() + 1 && stuffed.getId() == drink.getId() + 1);
        check("Pizza and drink have distinct labels",
                pizza.nutritionLabel().equals("760 kcal, 28 g protein")
                        && drink.nutritionLabel().equals("90 kcal, 0 g protein"));

        boolean sameBefore = pizza.getSupplierName().equals("City Foods")
                && drink.getSupplierName().equals("City Foods");
        supplier.setName("Steppe Foods");
        check("One rename reaches both items", sameBefore
                && pizza.getSupplierName().equals("Steppe Foods")
                && drink.getSupplierName().equals("Steppe Foods"));

        boolean rejected = false;
        try {
            new Drink("Water", 200, 0, 0, supplier, 0);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check("Zero volume is rejected", rejected);

        rejected = false;
        try {
            new Pizza("Plain", 1800, 700, 25, supplier, -1);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check("Negative toppings are rejected", rejected);

        rejected = false;
        try {
            new Drink("Water", 200, -1, 0, supplier, 250);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check("Negative calories are rejected", rejected);

        rejected = false;
        try {
            new MenuItem("  ", 100, 10, 0, supplier);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check("Blank item name is rejected", rejected);

        rejected = false;
        try {
            supplier.setName("  ");
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check("Invalid rename preserves the old name",
                rejected && supplier.getName().equals("Steppe Foods"));

        System.out.println("\n" + passed + "/" + total + " checks passed.");
        if (passed != total) {
            System.exit(1);
        }
    }
}