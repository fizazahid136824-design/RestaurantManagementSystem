
package com.restaurant.main;

import com.restaurant.dao.OrderDAO;

public class OrderTest {

    public static void main(String[] args) {

        OrderDAO dao = new OrderDAO();

        System.out.println("===== RESTAURANT ORDER MANAGEMENT =====");

        dao.displayOrders();
    }
}
