//public class Admin extends User {
//
//    public Admin() {
//        this.username = "admin";
//        this.password = "admin123";
//    }
//
//    @Override
//    public boolean login(String username, String password) {
//        return this.username.equals(username) && this.password.equals(password);
//    }
//}

import java.sql.*;

public class Admin extends User {
    private String name;

    @Override
    public boolean login(String username, String password) {
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                this.username = username;
                this.password = password;
                this.name = rs.getString("name");
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

