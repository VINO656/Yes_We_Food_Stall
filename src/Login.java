public class Login {

    public User performLogin(int role, String username, String password) {
        switch (role) {
            case 1: {
                Admin admin = new Admin();
                if (admin.login(username, password)) return admin;
                break;
            }
            case 2: {
                Employee emp = new Employee();
                if (emp.login(username, password)) return emp;
                break;
            }
            case 3: {
                Customer cust = new Customer();
                if (cust.login(username, password)) return cust;
                break;
            }
        }
        return null;  // login failed
    }
}
