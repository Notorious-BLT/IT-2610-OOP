package assignment2;

public class Main {
    public static void main(String[] args) {
        Supplier supplier = new Supplier("City Foods");
        Pizza pizza = new Pizza("Margherita", 1800, 760, 28, supplier, 2);
        Drink drink = new Drink("Iced tea", 400, 90, 0, supplier, 500);
        StuffedCrustPizza stuffed = new StuffedCrustPizza(
                "Veggie", 1800, 920, 34, supplier, 1);

        System.out.println("MENU");
        MenuItem[] menu = {pizza, drink, stuffed};
        for (MenuItem item : menu) {
            // println calls toString(), which in turn calls calculatePrice().
            System.out.println(item);
            System.out.println("  " + item.preparationMinutes() + " min | "
                    + item.nutritionLabel());
        }

        System.out.println("\nSUBCLASS METHODS");
        System.out.println("Margherita toppings = " + pizza.toppingCost() + " KZT");
        System.out.println("Large iced tea = " + drink.isLarge());
        System.out.println("Veggie ID = " + stuffed.getId());

        System.out.println("\nSHARED SUPPLIER");
        System.out.println("Before | Pizza = " + pizza.getSupplierName()
                + " | Drink = " + drink.getSupplierName());
        supplier.setName("Steppe Foods");
        System.out.println("After  | Pizza = " + pizza.getSupplierName()
                + " | Drink = " + drink.getSupplierName());

        System.out.println("\nVALIDATION");
        try {
            new Drink("Water", 200, 0, 0, supplier, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected 0 ml drink | " + e.getMessage());
        }
        System.out.println("Demo complete.");
    }
}