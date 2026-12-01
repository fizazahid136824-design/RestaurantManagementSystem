
package com.restaurant.dao;

import com.restaurant.model.Customer;
import com.restaurant.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerDAO {

    // Add Customer
    public void addCustomer(Customer customer) {

        String sql = "INSERT INTO CUSTOMER " +
                "(customer_name, phone, address) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getAddress());

            ps.executeUpdate();

            System.out.println("Customer Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display Customers
    public void displayCustomers() {

        String sql = "SELECT * FROM CUSTOMER";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("customer_id") + " | " +
                                rs.getString("customer_name") + " | " +
                                rs.getString("phone") + " | " +
                                rs.getString("address")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Update Customer Details
    public void updateCustomer(int customerId, String name,
                               String phone, String address) {

        String sql = "UPDATE CUSTOMER SET customer_name = ?, phone = ?, address = ? WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, address);
            ps.setInt(4, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Updated Successfully!");
            } else {
                System.out.println("Customer ID Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Customer
    public void deleteCustomer(int customerId) {

        String sql = "DELETE FROM CUSTOMER WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Deleted Successfully!");
            } else {
                System.out.println("Customer ID Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Customer cannot be deleted because related orders may exist.");
            e.printStackTrace();
        }
    }
}
