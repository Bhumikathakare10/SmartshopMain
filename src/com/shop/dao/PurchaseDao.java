package com.shop.dao;


import java.sql.*;

public class PurchaseDao {

    Connection con;

    // ================= CONSTRUCTOR =================
    public PurchaseDao(Connection con) {
        this.con = con;
    }

    // ================= ADD TO CART =================
    public void addToCart(int userId, int productId, int qty) throws Exception {

        String sql = "INSERT INTO cart(user_id, product_id, quantity) VALUES (?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.setInt(2, productId);
        ps.setInt(3, qty);

        ps.executeUpdate();

        System.out.println("Added to Cart Successfully");
    }

    // ================= ADD TO ORDERS (PURCHASE TABLE) =================
    public void addToOrders(int userId, String username, int productId, int qty) throws Exception {

        String sql = "INSERT INTO purchase(user_id, username, product_id, quantity) VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, userId);
        ps.setString(2, username);   // ✔ FIX: no more NULL
        ps.setInt(3, productId);
        ps.setInt(4, qty);

        ps.executeUpdate();

        System.out.println("Order Saved Successfully");
    }

    public void viewCart(int userId) throws Exception {

        String sql =
        "SELECT p.name, c.quantity, p.price " +
        "FROM cart c JOIN product p ON c.product_id = p.id " +
        "WHERE c.user_id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n===== CART =====");

        boolean found = false;
        double grandTotal = 0;

        while (rs.next()) {
            found = true;

            String name = rs.getString(1);
            int qty = rs.getInt(2);
            double price = rs.getDouble(3);

            double total = price * qty;
            grandTotal += total;

            System.out.println(name + " | " + qty + " | " + (int) total);
        }

        if (!found) {
            System.out.println("Cart is empty");
        } else {
            System.out.println("------------------------");
            System.out.println("Grand Total: " + (int) grandTotal);
        }
    }

    // ================= VIEW PURCHASE HISTORY =================
    public void viewPurchaseHistory(int userId) throws Exception {

        String sql =
        "SELECT u.username, p.name, pu.product_id, pu.quantity, p.price " +
        "FROM purchase pu " +
        "JOIN product p ON pu.product_id = p.id " +
        "JOIN users u ON pu.user_id = u.id " +
        "WHERE pu.user_id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        System.out.println("===== PURCHASE HISTORY =====");

        boolean found = false;

        while (rs.next()) {
            found = true;

            double total = rs.getInt(4) * rs.getDouble(5);

            System.out.println(
                "User: " + rs.getString(1) +
                " | Product: " + rs.getString(2) +
                " | Qty: " + rs.getInt(4) +
                " | Total Bill: " + total
            );
        }

        if (!found) {
            System.out.println("No purchase history found");
        }
    }
}