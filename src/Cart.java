import java.util.*;

public class Cart {
    private final List<FoodItem> menu;
    private final Map<FoodItem, Integer> items;
    private double total;

    public Cart(List<FoodItem> menu) {
        this.menu = Collections.unmodifiableList(menu);
        this.items = new LinkedHashMap<>();
        this.total = 0.0;
    }

    public void addItem(int id, int qty) {
        FoodItem f = findItem(id);
        if (f == null) throw new IllegalArgumentException("Invalid Food ID");
        items.merge(f, qty, Integer::sum);
        total += f.getUnitPrice() * qty;
    }

    public void removeItem(int id) {
        FoodItem f = findItem(id);
        if (f != null && items.containsKey(f)) {
            total -= f.getUnitPrice() * items.remove(f);
        }
    }

    public void updateItem(int id, int qty) {
        FoodItem f = findItem(id);
        if (f != null) {
            int oldQty = items.getOrDefault(f, 0);
            items.put(f, qty);
            total += f.getUnitPrice() * (qty - oldQty);
        }
    }

    public String generateBill() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n============= BILL =============\n");
        sb.append(String.format("%-20s %5s %10s\n", "Item", "Qty", "Amount"));
        sb.append("-------------------------------------\n");
        for (var e : items.entrySet()) {
            FoodItem fi = e.getKey(); int q = e.getValue();
            sb.append(String.format("%-20s %5d %10.2f\n",
                    fi.getName(), q, fi.getUnitPrice() * q));
        }
        sb.append("-------------------------------------\n");
        sb.append(String.format("TOTAL : ₹%.2f\n", total));
        sb.append("=====================================\n");
        return sb.toString();
    }

    private FoodItem findItem(int id) {
        return menu.stream().filter(f -> f.getId() == id).findFirst().orElse(null);
    }
}