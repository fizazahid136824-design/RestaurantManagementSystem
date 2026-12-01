
package com.restaurant.dao;

import com.restaurant.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReportsDAO {

    // 1. JOIN Report
    public void displayOrderReport() {

        String sql = "SELECT c.customer_name, o.order_id, " +
                "f.food_name, od.quantity, f.price, " +
                "(od.quantity * f.price) AS total " +
                "FROM CUSTOMER c " +
                "JOIN ORDERS o ON c.customer_id = o.customer_id " +
                "JOIN ORDER_DETAILS od ON o.order_id = od.order_id " +
                "JOIN FOOD f ON od.food_id = f.food_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- ORDER REPORT (JOIN) ---");

            while (rs.next()) {
                System.out.println(
                        "Customer: " + rs.getString("customer_name") +
                                " | Order ID: " + rs.getInt("order_id") +
                                " | Food: " + rs.getString("food_name") +
                                " | Quantity: " + rs.getInt("quantity") +
                                " | Price: " + rs.getDouble("price") +
                                " | Total: " + rs.getDouble("total")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. Subquery Report
    public void displayAboveAverageFood() {

        String sql = "SELECT food_name, price FROM FOOD " +
                "WHERE price > (SELECT AVG(price) FROM FOOD)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- FOODS ABOVE AVERAGE PRICE ---");

            while (rs.next()) {
                System.out.println(
                        "Food: " + rs.getString("food_name") +
                                " | Price: " + rs.getDouble("price")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. GROUP BY Report
    public void displayCustomerOrderCount() {

        String sql = "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
                "FROM CUSTOMER c " +
                "LEFT JOIN ORDERS o ON c.customer_id = o.customer_id " +
                "GROUP BY c.customer_id, c.customer_name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- CUSTOMER ORDER COUNT ---");

            while (rs.next()) {
                System.out.println(
                        "Customer: " + rs.getString("customer_name") +
                                " | Total Orders: " + rs.getInt("total_orders")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
