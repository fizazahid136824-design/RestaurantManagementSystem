
package com.restaurant.dao;

import com.restaurant.model.RestaurantOrder;
import com.restaurant.model.OrderDetail;
import com.restaurant.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.Statement;
import java.util.List;

public class OrderDAO {

    // Add Order with Multiple Food Items
    public int addOrderWithItems(int customerId, List<OrderDetail> items) {

        String orderSql = "INSERT INTO ORDERS " +
                "(customer_id, order_date, order_status) " +
                "VALUES (?, ?, ?)";

        String detailSql = "INSERT INTO ORDER_DETAILS " +
                "(order_id, food_id, quantity) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int orderId;

                try (PreparedStatement ps = con.prepareStatement(
                        orderSql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, customerId);
                    ps.setDate(2, Date.valueOf(java.time.LocalDate.now()));
                    ps.setString(3, "Pending");

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (rs.next()) {
                            orderId = rs.getInt(1);
                        } else {
                            throw new Exception("Order ID not generated!");
                        }
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(detailSql)) {

                    for (OrderDetail item : items) {
                        ps.setInt(1, orderId);
                        ps.setInt(2, item.getFoodId());
                        ps.setInt(3, item.getQuantity());
                        ps.addBatch();
                    }

                    ps.executeBatch();
                }

                con.commit();

                System.out.println("Order Placed Successfully!");
                System.out.println("Your Order ID: " + orderId);

                return orderId;

            } catch (Exception e) {
                con.rollback();
                System.out.println("Order Failed! Changes Rolled Back.");
                e.printStackTrace();
                return -1;

            } finally {
                con.setAutoCommit(true);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    // Old Add Order Method
    public void addOrder(RestaurantOrder order) {

        String sql = "INSERT INTO ORDERS " +
                "(customer_id, order_date, order_status) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, order.getCustomerId());
            ps.setDate(2, Date.valueOf(order.getOrderDate()));
            ps.setString(3, order.getOrderStatus());

            ps.executeUpdate();

            System.out.println("Order Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display All Orders
    public void displayOrders() {

        String sql = "SELECT o.order_id, c.customer_name, " +
                "o.order_date, o.order_status " +
                "FROM ORDERS o " +
                "INNER JOIN CUSTOMER c " +
                "ON o.customer_id = c.customer_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== ALL ORDERS =====");

            while (rs.next()) {
                System.out.println(
                        "Order ID: " + rs.getInt("order_id") +
                                " | Customer: " + rs.getString("customer_name") +
                                " | Date: " + rs.getDate("order_date") +
                                " | Status: " + rs.getString("order_status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Order Status
    public void updateOrderStatus(int orderId, String status) {

        String sql = "UPDATE ORDERS SET order_status = ? WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Order Status Updated Successfully!");
            } else {
                System.out.println("Order ID Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Cancel Order
    public void cancelOrder(int orderId) {
        updateOrderStatus(orderId, "Cancelled");
    }
}
