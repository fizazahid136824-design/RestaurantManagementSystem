
package com.restaurant.main;

import com.restaurant.dao.CustomerDAO;
import com.restaurant.model.Customer;

public class CustomerTest {

    public static void main(String[] args) {

        CustomerDAO dao = new CustomerDAO();

        Customer customer = new Customer(
                0,
                "Neha",
                "9876543213",
                "Rajkot"
        );

        dao.addCustomer(customer);

        System.out.println("\n===== ALL CUSTOMERS =====");

        dao.displayCustomers();
    }
}
