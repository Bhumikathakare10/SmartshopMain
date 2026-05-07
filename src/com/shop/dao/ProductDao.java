package com.shop.dao;


import java.sql.*;
import com.shop.util.DBConnection;

public class ProductDao {

    Connection con;

    public ProductDao() {
        try {
            this.con = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VIEW PRODUCTS (USER) =================
    public void viewProducts() throws Exception {

        String sql = "SELECT id, name, price FROM product";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        System.out.println("\n===== PRODUCT LIST =====");

        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("name") + " | " +
                (int) rs.getDouble("price")
            );
        }
    }

    // ================= SEARCH PRODUCT (USER) =================
    public void searchProduct(String name) throws Exception {

        String sql = "SELECT id, name, price FROM product WHERE name LIKE ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "%" + name + "%");

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        System.out.println("\n===== SEARCH RESULT =====");

        while (rs.next()) {
            found = true;

            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("name") + " | " +
                (int) rs.getDouble("price")
            );
        }

        if (!found) {
            System.out.println(" Product not available");
        }
    }

    // ================= GET QUANTITY (INTERNAL ONLY) =================
    public int getQuantity(int productId) throws Exception {

        String sql = "SELECT quantity FROM product WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, productId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt("quantity");
        }

        return 0;
    }

    // ================= UPDATE QUANTITY =================
    public void updateQuantity(int productId, int newQty) throws Exception {

        String sql = "UPDATE product SET quantity=? WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, newQty);
        ps.setInt(2, productId);

        ps.executeUpdate();
    }

    // ================= VIEW PRODUCTS FOR ADMIN =================
    public void viewProductsForAdmin() throws Exception {

        String sql = "SELECT * FROM product";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        System.out.println("\n===== PRODUCT LIST (ADMIN) =====");

        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("name") + " | " +
                (int) rs.getDouble("price") + " | " +
                rs.getInt("quantity")
            );
        }
    }
}