public class FoodItem {
    private final int id;
    private final String name;
    private final String category;
    private final double unitPrice;

    public FoodItem(int id, String name, String category, double unitPrice) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.unitPrice = unitPrice;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getUnitPrice() { return unitPrice; }

    @Override
    public String toString() {
        return String.format("%3d | %-20s | %-15s | ₹%.2f", id, name, category, unitPrice);
    }
}