
package com.restaurant.main;

import com.restaurant.dao.OrderDetailDAO;

public class OrderDetailTest {

    public static void main(String[] args) {

        OrderDetailDAO dao = new OrderDetailDAO();

        System.out.println("===== ORDER DETAILS MANAGEMENT =====");

        dao.displayOrderDetails();
    }
}
