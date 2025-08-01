//public class Customer extends User {
//
//    public Customer() {
//        this.username = "customer";
//        this.password = "cust123";
//    }
//
//    @Override
//    public boolean login(String username, String password) {
//        return this.username.equals(username) && this.password.equals(password);
//    }
//}

import java.sql.*;

public class Customer extends User {
    private String name;
    private String address;
    private String phone;
    private String email;

    @Override
    public boolean login(String username, String password) {
        String sql = "SELECT * FROM customer WHERE username = ? AND password = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                this.username = username;
                this.password = password;
                this.name = rs.getString("name");
                this.address = rs.getString("address");
                this.phone = rs.getString("phone");
                this.email = rs.getString("email");
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
