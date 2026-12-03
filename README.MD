# DemoBlaze E-Commerce Website – Automation Testing

## 📌 Project Overview

This project is an automated testing solution for the [DemoBlaze E-Commerce Website](https://www.demoblaze.com/index.html), developed using **Selenium WebDriver, Java, and TestNG**.

The main objective is to automate the testing of the website's core functionalities, including user authentication, product browsing, shopping cart operations, and the checkout process.

The project follows the **Page Object Model (POM)** design pattern to ensure code reusability, maintainability, and separation of test logic from page-specific functionality.

## 🛠️ Tools & Technologies

- **Programming Language:** Java
- **Automation Tool:** Selenium WebDriver 4.51.0
- **Testing Framework:** TestNG 7.12.0
- **Design Pattern:** Page Object Model (POM)
- **Build Management:** Maven
- **Reporting:** Extent Reports 5.1.2
- **IDE:** IntelliJ IDEA
- **Browser:** Microsoft Edge
- **Version Control:** Git & GitHub

## 🧪 Test Coverage

The automation suite covers the following website functionalities:

### 1. Authentication
- Successful user registration.
- Registration with an existing username.
- Registration with empty username and/or password fields.
- Login with valid credentials.
- Login with invalid credentials.
- Login with an unregistered username.
- Logout functionality.

### 2. Homepage & Product Catalog
- Verify homepage loading.
- Verify product categories (Phones, Laptops, and Monitors).
- Filter products by category.
- Open product details.
- Verify product information, including name, price, and description.

### 3. Product Details & Shopping Cart
- Verify added products in the shopping cart.
- Add multiple products to the cart.
- Verify cart total price.
- Remove products from the cart.
- Verify total price recalculation after removing products.
- Verify cart behavior when all products are removed.

### 4. Checkout & Place Order
- Open the Place Order modal.
- Complete an order using valid customer information.
- Submit an empty checkout form.
- Submit a partially completed checkout form.
- Verify purchase confirmation and transaction details.
- Close the checkout modal without completing an order.

## 🏗️ Framework Architecture

The project follows the **Page Object Model (POM)** architecture.

Each web page has its own dedicated page class containing its locators and reusable actions, while test classes contain the actual test scenarios and assertions.

### Key Components

- **BasePage:** Parent class for all page classes. Provides shared WebDriver functionality.
- **BaseTest:** Parent class for all test classes. Handles browser initialization, test setup, and teardown.
- **Page Classes:** Implement page-specific locators and reusable methods for interacting with the website.
- **Test Classes:** Contain automated test scenarios organized by functionality.
- **JavaScript Utility:** Provides reusable JavaScript functionality, including scrolling to elements to ensure they are visible before interaction.
- **Extent Reports:** Generates detailed HTML test execution reports, including test statuses, execution logs, and screenshots of failed tests.
- **TestNG XML:** Allows all test classes to be executed together through a single test suite.

## 📂 Project Structure

```text
DemoBlazeTest/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── com.demoblaze.pages/
│   │   │   │   ├── BasePage.java
│   │   │   │   ├── CartPage.java
│   │   │   │   ├── HomePage.java
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── ProductPage.java
│   │   │   │   └── SignUpPage.java
│   │   │   │
│   │   │   └── utilities/
│   │   │       ├── JavaScriptUtility.java
│   │   │       └── utility.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│           └── com.demoblaze.tests/
│               ├── BaseTest.java
│               ├── CartTest.java
│               ├── CheckOutTests.java
│               ├── HomePageTests.java
│               ├── LoginTest.java
│               ├── ProductPageTests.java
│               └── SignUpTest.java
│
├── reports/
│   └── myReport.html
│
├── testing.xml
├── pom.xml
└── README.md
```

## 📊 Test Execution & Reporting

The project uses **TestNG annotations** to manage test execution and browser lifecycle.

The test suite includes:
- `@BeforeSuite` and `@AfterSuite` for report initialization and finalization.
- `@BeforeClass` and `@AfterClass` for browser setup and teardown.
- `@BeforeMethod` and `@AfterMethod` for individual test setup and result handling.
- `@Test` for executing test scenarios.

### Extent Reports

Extent Reports is integrated to generate an HTML report containing:
- Individual test case names.
- Passed, failed, and skipped test statuses.
- Execution logs.
- Failure details and exception messages.
- Screenshots captured automatically when a test fails.

The report is generated at:

```text
reports/myReport.html
```

## ▶️ How to Run the Project

### Prerequisites

Make sure you have the following installed:

- Java JDK 21 or later.
- Maven.
- IntelliJ IDEA (or another Java IDE).
- Microsoft Edge browser.

### Steps

1. Clone the repository:

```bash
git clone https://github.com/Shahd11037/DemoBlazeAutomationTest.git
```

2. Open the project in IntelliJ IDEA.

3. Allow Maven to download and resolve the project dependencies.

4. Open `testing.xml` in the project root directory.

5. Right-click the XML file and select **Run 'testing.xml'**.

6. TestNG will execute all the test classes included in the suite.

7. Once execution is complete, the Extent Report will be generated and opened automatically.

Alternatively, you can execute the suite using Maven if the TestNG XML suite is configured in your Maven Surefire plugin.

## ✅ Test Results

- **Automated Test Cases Executed:** 25
- **Passed:** 25
- **Failed:** 0
- **Skipped:** 0
- **Pass Rate:** 100%

All executed test cases passed successfully.

## 🚀 Key Features

- Page Object Model implementation for maintainable and reusable code.
- TestNG annotations for structured test execution and lifecycle management.
- Centralized browser initialization and teardown.
- Reusable JavaScript utility for scrolling to web elements.
- Automated execution of multiple test classes through a TestNG XML suite.
- Extent Reports integration for detailed execution reporting.
- Automatic failure screenshots for easier debugging.
- Functional and negative test scenarios covering the main e-commerce workflows.

## 👥 Contributors

Developed collaboratively as a Software QA Automation project, with responsibilities divided across authentication, product catalog, shopping cart, and checkout modules.

## 🔗 Application Under Test

[DemoBlaze – E-Commerce Website](https://www.demoblaze.com/index.html)