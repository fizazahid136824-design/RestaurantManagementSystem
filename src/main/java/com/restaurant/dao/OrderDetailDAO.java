
package com.restaurant.dao;

import com.restaurant.model.OrderDetail;
import com.restaurant.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OrderDetailDAO {

    // Add order details
    public void addOrderDetail(OrderDetail detail) {

        String sql = "INSERT INTO ORDER_DETAILS " +
                "(order_id, food_id, quantity) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, detail.getOrderId());
            ps.setInt(2, detail.getFoodId());
            ps.setInt(3, detail.getQuantity());

            ps.executeUpdate();

            System.out.println("Order Detail Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display order details
    public void displayOrderDetails() {

        String sql = "SELECT od.detail_id, od.order_id, " +
                "c.customer_name, f.food_name, f.price, " +
                "od.quantity, (f.price * od.quantity) AS total " +
                "FROM ORDER_DETAILS od " +
                "JOIN ORDERS o ON od.order_id = o.order_id " +
                "JOIN CUSTOMER c ON o.customer_id = c.customer_id " +
                "JOIN FOOD f ON od.food_id = f.food_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== ORDER ITEM DETAILS =====");

            while (rs.next()) {

                System.out.println(
                        "Detail ID: " + rs.getInt("detail_id") +
                                " | Order ID: " + rs.getInt("order_id") +
                                " | Customer: " + rs.getString("customer_name") +
                                " | Food: " + rs.getString("food_name") +
                                " | Price: Rs. " + rs.getDouble("price") +
                                " | Quantity: " + rs.getInt("quantity") +
                                " | Total: Rs. " + rs.getDouble("total")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
