# Restaurant Management System

**BCA SIP-1 Project**  
**Marwadi University – Faculty of Computer Applications**  
**Academic Year: 2026–27**

## 1. Project Information

| Detail | Information |
|---|---|
| Project Name | Restaurant Management System |
| Course | Bachelor of Computer Applications (BCA) |
| Project Type | SIP-1 |
| University | Marwadi University |
| Student 1 | Fizz Zahid |
| Enrollment No. | 92500527149 |
| Student 2 | Vishwani |
| Enrollment No. | 92500527201 |
| Project Guide | Prof. Hardik Chavda |

## 2. Introduction

The Restaurant Management System is a project developed to demonstrate restaurant-related website functionality and database management operations.

The project consists of two separate components:

1. **Website Frontend:** Developed using HTML, CSS and JavaScript. It provides restaurant information, food menu, cart interface and customer registration form.
2. **Java Management Application:** Developed using Java and connected to MySQL database using JDBC. It manages customer records, food items, orders, billing, payment records and reports.

**Note:** The website frontend and Java–MySQL management application currently operate separately. The website is not connected to the Java database backend.

## 3. Project Objectives

- To manage customer information.
- To maintain food menu records.
- To handle customer orders.
- To calculate order bills.
- To maintain payment records.
- To generate useful reports using SQL queries.
- To provide a simple and user-friendly restaurant website.

## 4. Technologies Used

| Technology | Purpose |
|---|---|
| HTML5 | Website structure |
| CSS3 | Website styling and design |
| JavaScript | Website functionality |
| Java | Management application |
| JDBC | Java and MySQL connectivity |
| MySQL | Database management |
| IntelliJ IDEA | Java application development |

## 5. Main Features

### 5.1 Website Frontend

The website contains the following pages:

- Home Page
- Food Menu and Cart
- How to Order
- Customer Registration Form
- About Us
- Location

The website provides a frontend demonstration of restaurant information and menu-related functionality.

### 5.2 Java Management Application

The Java application contains the following modules:

**Customer Management**
- Add customer
- View customer records
- Update customer details
- Delete customer records

**Food Management**
- Add food items
- View food items
- Update food details
- Delete food items
- Search food items

**Order Management**
- Place orders with multiple food items
- View order details
- Update order status
- Cancel orders

**Billing and Payment**
- Calculate order bills
- Calculate item totals using food price and quantity
- Store payment records
- View payment details

**Reports**
- Order report using JOIN
- Food items above average price using a subquery
- Customer order count using GROUP BY

## 6. Database Design

The project uses a MySQL database named `RestaurantDB`.

The main database tables are:

### CUSTOMER
Stores customer information.

- customer_id
- customer_name
- phone
- address

### FOOD
Stores food item information.

- food_id
- food_name
- category
- price

### ORDERS
Stores customer order information.

- order_id
- customer_id
- order_date
- order_status

### ORDER_DETAILS
Stores food items and quantities included in orders.

- detail_id
- order_id
- food_id
- quantity

### PAYMENT
Stores payment information.

- payment_id
- order_id
- payment_date
- amount
- payment_method
- payment_status

## 7. Database Relationships

- A customer can have multiple orders.
- An order can contain multiple order details.
- Each order detail references a food item.
- Payment records are associated with orders.

## 8. Project Structure

The Java application follows a package-based structure:

```text
RestaurantManagementFinal/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── restaurant/
│       │           ├── dao/
│       │           │   ├── CustomerDAO.java
│       │           │   ├── FoodDAO.java
│       │           │   ├── OrderDAO.java
│       │           │   └── TableDAO.java
│       │           │
│       │           ├── model/
│       │           │   ├── Food.java
│       │           │   └── Customer.java
│       │           │
│       │           └── util/
│       │               └── DBConnection.java
│       │
│       └── resources/
│           └── static/
│               ├── HTML files
│               ├── CSS files
│               └── JavaScript files
│
├── pom.xml
└── README.md
```

*Note: This is a simplified representation of the project structure. Keep the actual filenames and folders consistent with your IntelliJ project.*

## 9. Software Requirements

- Java Development Kit (JDK 17)
- MySQL Server
- IntelliJ IDEA
- Maven
- MySQL Connector/J
- Web Browser

## 10. Installation and Setup

### Step 1: Install Required Software

Install JDK 17, MySQL Server and IntelliJ IDEA.

### Step 2: Open the Project

1. Open IntelliJ IDEA.
2. Select Open.
3. Choose the RestaurantManagementFinal project folder.
4. Allow Maven dependencies to load.

### Step 3: Create the Database

Open MySQL and create the database:

```sql
CREATE DATABASE RestaurantDB;
```

Select the database:

```sql
USE RestaurantDB;
```

Create the required tables using the project's actual database schema.

**Important:** Use the final SQL schema from your working project. Do not execute an unverified SQL script that drops or recreates the existing database.

### Step 4: Configure Database Connection

Open `DBConnection.java`.

Configure the following details according to your local MySQL installation:

- Database URL
- MySQL username
- MySQL password

Do not upload your actual database password to GitHub.

### Step 5: Run the Java Application

1. Open the Java project in IntelliJ IDEA.
2. Check the database connection.
3. Locate the main application class.
4. Run the main method.
5. Select the required operation from the console menu.

## 11. SQL Concepts Used

### JOIN

Used to combine information from CUSTOMER, ORDERS, ORDER_DETAILS and FOOD tables.

### Subquery

Used to find food items whose prices are greater than the average food price.

### GROUP BY

Used to count the number of orders for each customer.

## 12. Application Workflow

1. User selects an operation from the main menu.
2. RestaurantApp receives the input.
3. The related DAO class handles the database operation.
4. JDBC establishes the database connection.
5. MySQL processes the query.
6. The result is displayed in the console.

## 13. Future Scope

The project can be improved in the future by:

- Connecting the website frontend with the Java backend.
- Adding user authentication.
- Developing an online ordering system.
- Adding online payment gateway integration.
- Improving the user interface.
- Adding more detailed reports.

## 14. Conclusion

The Restaurant Management System demonstrates the use of website development, Java programming, JDBC connectivity and MySQL database management.

The Java application provides customer, food, order, billing, payment record and report management functionalities. The website frontend demonstrates restaurant information and menu-related interfaces.

This project helped in understanding Java application development, database connectivity and SQL operations.

---

**Project Guide:** Prof. Hardik Chavda  
**University:** Marwadi University  
**Academic Year:** 2026–27