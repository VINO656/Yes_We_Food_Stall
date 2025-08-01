//import java.util.*;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        Login loginSystem = new Login(); // Login handler
//
//        System.out.println("Welcome to Food Ordering System!");
//        System.out.println("Select your role to login:");
//        System.out.println("1. Admin");
//        System.out.println("2. Employee");
//        System.out.println("3. Customer");
//
//        System.out.print("Enter choice: ");
//        int role = sc.nextInt();
//        sc.nextLine(); // consume newline
//
//        System.out.print("Enter username: ");
//        String username = sc.nextLine();
//
//        System.out.print("Enter password: ");
//        String password = sc.nextLine();
//
//        // Perform login
//        User user = loginSystem.performLogin(role, username, password);
//
//        if (user == null) {
//            System.out.println("Login failed! Invalid username or password.");
//            sc.close();
//            return;
//        }
//
//        System.out.println("Login successful as: " + user.getClass().getSimpleName());
//
//        // Based on role
//        if (user instanceof Customer) {
//            // Build menu (category as String)
//            List<FoodItem> menu = List.of(
//                    new FoodItem(1, "Paneer Tikka", "Starter", 150),
//                    new FoodItem(2, "Caesar Salad", "Salad", 130),
//                    new FoodItem(3, "Tomato Soup", "Soup", 90),
//                    new FoodItem(4, "Veg Biryani", "Main Course", 180),
//                    new FoodItem(5, "Butter Chicken", "Main Course", 240),
//                    new FoodItem(6, "Garlic Naan", "Bread", 40),
//                    new FoodItem(7, "Gulab Jamun", "Dessert", 70),
//                    new FoodItem(8, "Lime Soda", "Beverage", 45)
//            );
//
//            // Show menu
//            System.out.println("\n********** HOTEL MENU **********");
//            menu.forEach(System.out::println);
//
//            Cart cart = new Cart(menu);
//
//            System.out.println("\nAdd items to your cart. Enter -1 to finish.");
//            while (true) {
//                System.out.print("Enter Food ID to add: ");
//                int id = sc.nextInt();
//                if (id == -1) break;
//
//                System.out.print("Enter quantity: ");
//                int qty = sc.nextInt();
//
//                try {
//                    cart.addItem(id, qty);
//                    System.out.println("✅ Item added to cart!\n");
//                } catch (IllegalArgumentException e) {
//                    System.out.println("⚠️ " + e.getMessage());
//                }
//            }
//
//            // Final bill
//            System.out.println(cart.generateBill());
//
//        } else if (user instanceof Admin) {
//            System.out.println("Welcome, Admin! (Admin features coming soon...)");
//
//        } else if (user instanceof Employee) {
//            System.out.println("Welcome, Employee! (Employee features coming soon...)");
//        }
//
//        sc.close();
//    }
//}

import java.util.*;
import java.sql.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login loginSystem = new Login(); // Handles DB-based login

        System.out.println("Welcome to Yes_We_Food_Hall!");
        System.out.println("Select your role to login:");
        System.out.println("1. Admin");
        System.out.println("2. Employee");
        System.out.println("3. Customer");

        System.out.print("Enter choice: ");
        int role = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        // Perform login
        User user = loginSystem.performLogin(role, username, password);

        if (user == null) {
            System.out.println("❌ Login failed! Invalid username or password.");
            sc.close();
            return;
        }

        System.out.println("✅ Login successful as: " + user.getClass().getSimpleName());

        if (user instanceof Customer) {
            // ✅ Fetch menu from DB
            FoodItemDAO foodItemDAO = new FoodItemDAO();
            List<FoodItem> menu = foodItemDAO.getAllFoodItems();

            if (menu.isEmpty()) {
                System.out.println("⚠️ Menu is empty. Please contact admin.");
                return;
            }

            System.out.println("\n********** HOTEL MENU **********");
            menu.forEach(System.out::println);

            Cart cart = new Cart(menu);

            System.out.println("\n🛒 Add items to your cart. Enter -1 to finish.");
            while (true) {
                System.out.print("Enter Food ID to add: ");
                int id = sc.nextInt();
                if (id == -1) break;

                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                try {
                    cart.addItem(id, qty);
                    System.out.println("✅ Item added to cart!\n");
                } catch (IllegalArgumentException e) {
                    System.out.println("⚠️ " + e.getMessage());
                }
            }

            // Final bill
            System.out.println(cart.generateBill());

            // (Optional) You can now add order saving to DB here
            // orderDAO.saveOrder(...)

        } else if (user instanceof Admin) {
            System.out.println("Welcome, Admin! (Admin features coming soon...)");

        } else if (user instanceof Employee) {
            System.out.println("Welcome, Employee! (Employee features coming soon...)");
        }

        sc.close();
    }
}
