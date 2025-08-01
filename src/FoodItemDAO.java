import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodItemDAO {

    // Fetch all food items from DB
    public List<FoodItem> getAllFoodItems() {
        List<FoodItem> menu = new ArrayList<>();
        String sql = "SELECT * FROM food_items";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String category = rs.getString("category");
                double price = rs.getDouble("unit_price");

                FoodItem item = new FoodItem(id, name, category, price);
                menu.add(item);
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to load food items from DB.");
            e.printStackTrace();
        }

        return menu;
    }

    // Optional: Add a new food item (for Admin use later)
    public boolean addFoodItem(FoodItem item) {
        String sql = "INSERT INTO food_items (name, category, unit_price) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, item.getName());
            stmt.setString(2, item.getCategory());
            stmt.setDouble(3, item.getUnitPrice());

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
