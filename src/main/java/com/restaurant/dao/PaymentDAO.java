
package com.restaurant.dao;

import com.restaurant.model.Payment;
import com.restaurant.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

public class PaymentDAO {

    // Add new payment
    public void addPayment(Payment payment) {

        String sql = "INSERT INTO PAYMENT " +
                "(order_id, payment_date, amount, payment_method, payment_status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, payment.getOrderId());
            ps.setDate(2, Date.valueOf(payment.getPaymentDate()));
            ps.setDouble(3, payment.getAmount());
            ps.setString(4, payment.getPaymentMethod());
            ps.setString(5, payment.getPaymentStatus());

            ps.executeUpdate();

            System.out.println("Payment Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display all payments
    public void displayPayments() {

        String sql = "SELECT p.payment_id, p.order_id, " +
                "c.customer_name, p.payment_date, p.amount, " +
                "p.payment_method, p.payment_status " +
                "FROM PAYMENT p " +
                "JOIN ORDERS o ON p.order_id = o.order_id " +
                "JOIN CUSTOMER c ON o.customer_id = c.customer_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== PAYMENT DETAILS =====");

            while (rs.next()) {

                System.out.println(
                        "Payment ID: " + rs.getInt("payment_id") +
                                " | Order ID: " + rs.getInt("order_id") +
                                " | Customer: " + rs.getString("customer_name") +
                                " | Date: " + rs.getDate("payment_date") +
                                " | Amount: Rs. " + rs.getDouble("amount") +
                                " | Method: " + rs.getString("payment_method") +
                                " | Status: " + rs.getString("payment_status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Generate bill for an order
    public void generateBill(int orderId) {

        String sql = "SELECT c.customer_name, o.order_date, " +
                "f.food_name, f.price, od.quantity, " +
                "(f.price * od.quantity) AS total " +
                "FROM ORDERS o " +
                "JOIN CUSTOMER c ON o.customer_id = c.customer_id " +
                "JOIN ORDER_DETAILS od ON o.order_id = od.order_id " +
                "JOIN FOOD f ON od.food_id = f.food_id " +
                "WHERE o.order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n========== RESTAURANT BILL ==========");

                double grandTotal = 0;
                boolean found = false;

                while (rs.next()) {

                    if (!found) {
                        System.out.println("Order ID: " + orderId);
                        System.out.println("Customer: " +
                                rs.getString("customer_name"));
                        System.out.println("Order Date: " +
                                rs.getDate("order_date"));
                        System.out.println("------------------------------------");
                        found = true;
                    }

                    System.out.println(
                            rs.getString("food_name") +
                                    " | Price: Rs. " + rs.getDouble("price") +
                                    " | Quantity: " + rs.getInt("quantity") +
                                    " | Total: Rs. " + rs.getDouble("total")
                    );

                    grandTotal += rs.getDouble("total");
                }

                if (found) {
                    System.out.println("------------------------------------");
                    System.out.println("GRAND TOTAL: Rs. " + grandTotal);
                    System.out.println("====================================");
                } else {
                    System.out.println("No order details found for Order ID: "
                            + orderId);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Calculate total amount of an order
    public double getOrderTotal(int orderId) {

        String sql = "SELECT SUM(f.price * od.quantity) AS grand_total " +
                "FROM ORDER_DETAILS od " +
                "JOIN FOOD f ON od.food_id = f.food_id " +
                "WHERE od.order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("grand_total");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

}
