
package com.restaurant.main;

import com.restaurant.dao.PaymentDAO;

public class PaymentTest {

    public static void main(String[] args) {

        PaymentDAO dao = new PaymentDAO();

        System.out.println("===== RESTAURANT PAYMENT MANAGEMENT =====");

        dao.displayPayments();
    }
}
