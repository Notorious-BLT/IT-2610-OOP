package assignment2;

public class Supplier {
    private String name;

    public Supplier(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Supplier name is required");
        }
        this.name = name.strip();
    }
}