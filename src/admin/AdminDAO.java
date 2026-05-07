package admin;

import java.sql.*;

public class AdminDAO
{

    Connection con;

    public AdminDAO(Connection con) {
        this.con = con;
    }

    // 1. Add Product
    public void addProduct(int id, String name, double price, int quantity) throws Exception {

        String sql = "INSERT INTO product VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setDouble(3, price);
        ps.setInt(4, quantity);

        ps.executeUpdate();

        System.out.println("Product Added Successfully");
    }

    public void checkStock(int productId) throws Exception {

        String sql = "SELECT quantity FROM product WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, productId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Available Stock: " + rs.getInt("quantity"));
        } else {
            System.out.println("Product not found");
        }
    }

    public void viewUsers() throws Exception {
        String sql = "SELECT * FROM users";
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        System.out.println("===== USERS LIST =====");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " + rs.getString(2));
        }
    }
    //User History Method

    public void viewUserHistory(String username) throws Exception {

        String sql =
        "SELECT p.name, pu.quantity, (p.price * pu.quantity) AS total " +
        "FROM purchase pu " +
        "JOIN product p ON pu.product_id = p.id " +
        "JOIN users u ON pu.user_id = u.id " +
        "WHERE u.username=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, username);

        ResultSet rs = ps.executeQuery();

        System.out.println("===== USER PURCHASE HISTORY =====");

        while (rs.next()) {

            System.out.println(
                rs.getString(1) + " | " +
                rs.getInt(2) + " | " +
                rs.getDouble("total")
            );
        }
    }
    //update product

    public void updateProduct(int id, String name, double price, int quantity) throws Exception {

        String sql = "UPDATE product SET name=?, price=?, quantity=? WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setDouble(2, price);
        ps.setInt(3, quantity);
        ps.setInt(4, id);

        ps.executeUpdate();

        System.out.println("Product Updated Successfully");
    }

    public void deleteProduct(int id) throws Exception {
        String sql = "DELETE FROM product WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();
        System.out.println("Product Deleted Successfully");
    }
    //Calculate Bill method

    public void calculateTotalBill(int userId) throws Exception {

        String sql =
        "SELECT SUM(p.price * c.quantity) AS total " +
        "FROM cart c JOIN product p ON c.product_id = p.id " +
        "WHERE c.user_id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Total Bill: " + rs.getDouble("total"));
        }
    }
//Total Purchase
    public void totalPurchaseAmount() throws Exception {

        String sql =
        "SELECT SUM(p.price * pu.quantity) AS total " +
        "FROM purchase pu JOIN product p ON pu.product_id = p.id";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            System.out.println("Total Purchase Amount: " + rs.getDouble("total"));
        }
    }
}
