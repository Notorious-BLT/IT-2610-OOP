package assignment2;

public class NutritionInfo {
    private final int calories;
    private final int proteinGrams;

    public NutritionInfo(int calories, int proteinGrams) {
        if (calories < 0 || proteinGrams < 0) {
            throw new IllegalArgumentException("Nutrition values cannot be negative");
        }
        this.calories = calories;
        this.proteinGrams = proteinGrams;
    }

    public String describe() {
        return calories + " kcal, " + proteinGrams + " g protein";
    }
}