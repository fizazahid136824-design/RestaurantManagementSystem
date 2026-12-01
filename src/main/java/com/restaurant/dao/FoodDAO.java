
package com.restaurant.dao;

import com.restaurant.model.Food;
import com.restaurant.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FoodDAO {

    // Add Food
    public void addFood(Food food) {

        String sql = "INSERT INTO FOOD " +
                "(food_name, category, price) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, food.getFoodName());
            ps.setString(2, food.getCategory());
            ps.setDouble(3, food.getPrice());

            ps.executeUpdate();
            System.out.println("Food Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display All Food
    public void displayFood() {

        String sql = "SELECT * FROM FOOD";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== FOOD MENU =====");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("food_id") + " | " +
                                rs.getString("food_name") + " | " +
                                rs.getString("category") + " | Rs. " +
                                rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Food Price
    public void updateFoodPrice(int foodId, double price) {

        String sql = "UPDATE FOOD SET price = ? WHERE food_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setInt(2, foodId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Food Price Updated Successfully!");
            } else {
                System.out.println("Food ID Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Food
    public void deleteFood(int foodId) {

        String sql = "DELETE FROM FOOD WHERE food_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, foodId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Food Deleted Successfully!");
            } else {
                System.out.println("Food ID Not Found!");
            }

        } catch (Exception e) {
            System.out.println(
                    "Cannot Delete Food! It may be used in existing orders."
            );
        }
    }

    // Search Food by Category
    public void searchFoodByCategory(String category) {

        String sql = "SELECT * FROM FOOD WHERE category = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                System.out.println("\n===== SEARCH RESULTS =====");

                while (rs.next()) {
                    found = true;

                    System.out.println(
                            rs.getInt("food_id") + " | " +
                                    rs.getString("food_name") + " | " +
                                    rs.getString("category") + " | Rs. " +
                                    rs.getDouble("price")
                    );
                }

                if (!found) {
                    System.out.println("No Food Found in This Category!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
