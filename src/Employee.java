//public class Employee extends User {
//
//    public Employee() {
//        this.username = "employee";
//        this.password = "emp123";
//    }
//
//    @Override
//    public boolean login(String username, String password) {
//        return this.username.equals(username) && this.password.equals(password);
//    }
//}
import java.sql.*;

public class Employee extends User {
    private String name;
    private String phone;
    private String email;
    private String role;

    @Override
    public boolean login(String username, String password) {
        String sql = "SELECT * FROM employee WHERE username = ? AND password = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                this.username = username;
                this.password = password;
                this.name = rs.getString("name");
                this.phone = rs.getString("phone");
                this.email = rs.getString("email");
                this.role = rs.getString("role");
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

