package com.shop.main;

import java.sql.Connection;
import java.util.Scanner;

import com.shop.dao.*;
import com.shop.model.User;
import com.shop.util.DBConnection;

import admin.AdminDAO;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    static UserDao userDao = new UserDao();
    static ProductDao productDao = new ProductDao();
    static PurchaseDao purchaseDao;

    public static void main(String[] args) throws Exception {

        Connection con = DBConnection.getConnection();

        purchaseDao = new PurchaseDao(con);
        AdminDAO adminDao = new AdminDAO(con);

        while (true) {

            System.out.println("\n===== SMART SHOP =====");
            System.out.println("1. Register");
            System.out.println("2. User Login");
            System.out.println("3. View Products (Guest)");
            System.out.println("4. Admin Login");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                // ================= REGISTER =================
                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Mobile: ");
                    String mobile = sc.next();

                    System.out.print("Enter City: ");
                    String city = sc.next();

                    System.out.print("Enter Pincode: ");
                    String pincode = sc.next();

                    System.out.print("Enter Password: ");
                    String password = sc.next();

                    User user = new User();
                    user.setUsername(name);
                    user.setPassword(password);
                    user.setMobile(mobile);
                    user.setCity(city);
                    user.setPincode(pincode);

                    userDao.register(user);

                    System.out.println("Registered Successfully!");
                    break;

                // ================= USER LOGIN =================
                case 2:

                    System.out.print("Enter Username: ");
                    String uname = sc.next();

                    System.out.print("Enter Password: ");
                    String pass = sc.next();

                    int userId = userDao.login(uname, pass);

                    if (userId != -1) {

                        System.out.println("Login Success");
                        System.out.println("Welcome " + uname);

                        userMenu(userId, uname, adminDao);

                    } else {
                        System.out.println("Invalid Login");
                    }

                    break;

                // ================= VIEW PRODUCTS =================
                case 3:
                    productDao.viewProducts();
                    break;

                // ================= ADMIN LOGIN =================
                case 4:

                    System.out.print("Admin Username: ");
                    String aUser = sc.next();

                    System.out.print("Admin Password: ");
                    String aPass = sc.next();

                    if (aUser.equals("Bhumika") && aPass.equals("BhumikaVelocity")) {

                        System.out.println("===== ADMIN ACCESS GRANTED =====");

                        adminMenu(adminDao);

                    } else {
                        System.out.println("Invalid Admin Login");
                    }

                    break;

                // ================= EXIT =================
                case 5:
                    System.out.println("Thank you for using SMART SHOP!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ================= USER MENU =================
    public static void userMenu(int userId, String uname, AdminDAO admin) throws Exception {

        while (true) {

            System.out.println("\n===== USER DASHBOARD =====");
            System.out.println("1. View Products");
            System.out.println("2. Search Product");
            System.out.println("3. Add to Cart + Order");
            System.out.println("4. View Cart");
            System.out.println("5. View Purchase History");
            System.out.println("6. Logout");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
            	productDao.viewProducts();
                break;

                case 2:
                    System.out.print("Enter product name: ");
                    productDao.searchProduct(sc.next());
                    break;

                case 3:

                    System.out.print("Product ID: ");
                    int pid = sc.nextInt();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    int stock = productDao.getQuantity(pid);

                    if (stock >= qty) {

                        purchaseDao.addToCart(userId, pid, qty);
                        purchaseDao.addToOrders(userId, uname, pid, qty);

                        productDao.updateQuantity(pid, stock - qty);

                        System.out.println("Purchase Successful!");

                    } else {
                        System.out.println("Not enough stock!");
                    }
                    break;

                case 4:
                    purchaseDao.viewCart(userId);
                    break;

                case 5:
                    purchaseDao.viewPurchaseHistory(userId);
                    break;

                case 6:
                    System.out.println("Logged out successfully!");
                    return;
            }
        }
    }

    // ================= ADMIN MENU =================
    public static void adminMenu(AdminDAO admin) throws Exception {

        while (true) {

            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. Add Product");
            System.out.println("2. Check Stock");
            System.out.println("3. View Users");
            System.out.println("4. View User History");
            System.out.println("5. Update Product");
            System.out.println("6. Delete Product");
            System.out.println("7. Total Purchase Amount");
            System.out.println("8. Exit Admin");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Name: ");
                    String name = sc.next();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    admin.addProduct(id, name, price, qty);
                    break;

                case 2:
                    System.out.print("Product ID: ");
                    admin.checkStock(sc.nextInt());
                    break;

                case 3:
                    admin.viewUsers();
                    break;

                case 4:
                    System.out.print("Username: ");
                    admin.viewUserHistory(sc.next());
                    break;

                case 5:
                    System.out.print("Product ID: ");
                    int uid = sc.nextInt();

                    System.out.print("Name: ");
                    String n = sc.next();

                    System.out.print("Price: ");
                    double pr = sc.nextDouble();

                    System.out.print("Quantity: ");
                    int st = sc.nextInt();

                    admin.updateProduct(uid, n, pr, st);
                    break;

                case 6:
                    System.out.print("Product ID: ");
                    admin.deleteProduct(sc.nextInt());
                    break;

                case 7:
                    admin.totalPurchaseAmount();
                    break;

                case 8:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
