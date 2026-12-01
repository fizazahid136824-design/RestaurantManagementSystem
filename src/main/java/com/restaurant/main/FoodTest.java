
package com.restaurant.main;

import com.restaurant.dao.FoodDAO;

public class FoodTest {

    public static void main(String[] args) {

        FoodDAO dao = new FoodDAO();

        System.out.println("===== RESTAURANT FOOD MANAGEMENT =====");

        dao.displayFood();
    }
}
