
package com.restaurant.main;

import com.restaurant.dao.CustomerDAO;
import com.restaurant.dao.FoodDAO;
import com.restaurant.dao.OrderDAO;
import com.restaurant.dao.OrderDetailDAO;
import com.restaurant.dao.PaymentDAO;
import com.restaurant.dao.ReportsDAO;

import com.restaurant.model.Customer;
import com.restaurant.model.Food;
import com.restaurant.model.OrderDetail;
import com.restaurant.model.Payment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class RestaurantApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerDAO customerDAO = new CustomerDAO();
        FoodDAO foodDAO = new FoodDAO();
        OrderDAO orderDAO = new OrderDAO();
        OrderDetailDAO detailDAO = new OrderDetailDAO();
        PaymentDAO paymentDAO = new PaymentDAO();
        ReportsDAO reportsDAO = new ReportsDAO();

        int choice;

        do {
            System.out.println("\n======================================");
            System.out.println("      RESTAURANT MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Customer Management");
            System.out.println("2. Food Menu Management");
            System.out.println("3. Order Management");
            System.out.println("4. Order Details");
            System.out.println("5. Billing and Payment");
            System.out.println("6. Reports");
            System.out.println("7. Exit");
            System.out.println("======================================");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    customerMenu(sc, customerDAO);
                    break;

                case 2:
                    foodMenu(sc, foodDAO);
                    break;

                case 3:
                    orderMenu(sc, orderDAO);
                    break;

                case 4:
                    detailDAO.displayOrderDetails();
                    break;

                case 5:
                    paymentMenu(sc, paymentDAO);
                    break;

                case 6:
                    reportsMenu(sc, reportsDAO);
                    break;

                case 7:
                    System.out.println(
                            "Thank you for using Restaurant Management System!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }

    // CUSTOMER MANAGEMENT

    public static void customerMenu(Scanner sc, CustomerDAO dao) {

        int choice;

        do {
            System.out.println("\n===== CUSTOMER MANAGEMENT =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    dao.addCustomer(
                            new Customer(0, name, phone, address)
                    );
                    break;

                case 2:
                    dao.displayCustomers();
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    System.out.print("Enter New Address: ");
                    String newAddress = sc.nextLine();

                    dao.updateCustomer(
                            updateId, newName, newPhone, newAddress
                    );
                    break;

                case 4:
                    System.out.print("Enter Customer ID to Delete: ");
                    dao.deleteCustomer(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    // FOOD MENU MANAGEMENT

    public static void foodMenu(Scanner sc, FoodDAO dao) {

        int choice;

        do {
            System.out.println("\n===== FOOD MENU MANAGEMENT =====");
            System.out.println("1. Add Food");
            System.out.println("2. View Food");
            System.out.println("3. Update Food Price");
            System.out.println("4. Delete Food");
            System.out.println("5. Search Food by Category");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Food Name: ");
                    String foodName = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    dao.addFood(
                            new Food(0, foodName, category, price)
                    );
                    break;

                case 2:
                    dao.displayFood();
                    break;

                case 3:
                    System.out.print("Enter Food ID: ");
                    int foodId = sc.nextInt();

                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();

                    dao.updateFoodPrice(foodId, newPrice);
                    break;

                case 4:
                    System.out.print("Enter Food ID to Delete: ");
                    dao.deleteFood(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter Food Category: ");
                    String searchCategory = sc.nextLine();

                    dao.searchFoodByCategory(searchCategory);
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }

    // ORDER MANAGEMENT

    public static void orderMenu(Scanner sc, OrderDAO dao) {

        int choice;

        do {
            System.out.println("\n===== ORDER MANAGEMENT =====");
            System.out.println("1. Place New Order");
            System.out.println("2. View All Orders");
            System.out.println("3. Update Order Status");
            System.out.println("4. Cancel Order");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();

                    System.out.print("How many food items? ");
                    int count = sc.nextInt();

                    if (count <= 0) {
                        System.out.println("Please enter a valid item count!");
                        break;
                    }

                    List<OrderDetail> items = new ArrayList<>();

                    for (int i = 1; i <= count; i++) {

                        System.out.println("\nFood Item " + i);

                        System.out.print("Enter Food ID: ");
                        int foodId = sc.nextInt();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        if (foodId <= 0 || quantity <= 0) {
                            System.out.println(
                                    "Invalid Food ID or Quantity!"
                            );
                            items.clear();
                            break;
                        }

                        items.add(
                                new OrderDetail(0, 0, foodId, quantity)
                        );
                    }

                    if (!items.isEmpty()) {
                        dao.addOrderWithItems(customerId, items);
                    }
                    break;

                case 2:
                    dao.displayOrders();
                    break;

                case 3:
                    System.out.print("Enter Order ID: ");
                    int orderId = sc.nextInt();

                    System.out.println("1. Pending");
                    System.out.println("2. Preparing");
                    System.out.println("3. Completed");

                    System.out.print("Choose New Status: ");
                    int statusChoice = sc.nextInt();

                    if (statusChoice == 1) {
                        dao.updateOrderStatus(orderId, "Pending");
                    } else if (statusChoice == 2) {
                        dao.updateOrderStatus(orderId, "Preparing");
                    } else if (statusChoice == 3) {
                        dao.updateOrderStatus(orderId, "Completed");
                    } else {
                        System.out.println("Invalid Status!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Order ID to Cancel: ");
                    dao.cancelOrder(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    // BILLING AND PAYMENT

    public static void paymentMenu(Scanner sc, PaymentDAO dao) {

        int choice;

        do {
            System.out.println("\n===== BILLING AND PAYMENT =====");
            System.out.println("1. Generate Bill");
            System.out.println("2. Add Payment");
            System.out.println("3. View Payment Details");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Order ID: ");
                    int billOrderId = sc.nextInt();

                    dao.generateBill(billOrderId);
                    break;

                case 2:
                    System.out.print("Enter Order ID: ");
                    int orderId = sc.nextInt();

                    double amount = dao.getOrderTotal(orderId);

                    if (amount < 0) {
                        System.out.println("Unable to calculate bill.");
                        break;
                    }

                    if (amount == 0) {
                        System.out.println("No order items found!");
                        break;
                    }

                    System.out.println("Total Amount: Rs. " + amount);

                    System.out.println("1. Cash");
                    System.out.println("2. UPI");
                    System.out.println("3. Card");

                    System.out.print("Choose Payment Method: ");
                    int methodChoice = sc.nextInt();

                    String method;

                    if (methodChoice == 1) {
                        method = "Cash";
                    } else if (methodChoice == 2) {
                        method = "UPI";
                    } else if (methodChoice == 3) {
                        method = "Card";
                    } else {
                        System.out.println("Invalid Payment Method!");
                        break;
                    }

                    Payment payment = new Payment(
                            0,
                            orderId,
                            LocalDate.now(),
                            amount,
                            method,
                            "Paid"
                    );

                    dao.addPayment(payment);
                    break;

                case 3:
                    dao.displayPayments();
                    break;

                case 4:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }

    // REPORTS MENU

    public static void reportsMenu(Scanner sc, ReportsDAO dao) {

        int choice;

        do {
            System.out.println("\n===== REPORTS MENU =====");
            System.out.println("1. JOIN Report");
            System.out.println("2. Subquery Report");
            System.out.println("3. GROUP BY Report");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    dao.displayOrderReport();
                    break;

                case 2:
                    dao.displayAboveAverageFood();
                    break;

                case 3:
                    dao.displayCustomerOrderCount();
                    break;

                case 4:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }
}
