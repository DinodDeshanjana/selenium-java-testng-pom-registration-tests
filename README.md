# Selenium Java TestNG - Registration Automation

## 📌 Project Overview

This project is a **UI Automation Testing framework** built using **Selenium WebDriver, Java, and TestNG**.
It automates the **user registration functionality** of a demo web application using the **Page Object Model (POM)** design pattern.

---

## 🚀 Technologies Used

* Java
* Selenium WebDriver
* TestNG
* Maven (optional if you used it)
* ChromeDriver

---

## 🧪 Test Scenario Covered

### ✅ User Registration (Positive Test Case)

* Navigate to the registration page
* Enter user details:

  * First Name
  * Last Name
  * Email
  * Country
  * Username
  * Password
  * Confirm Password
* Submit the registration form
* Verify successful registration message

---

## 🏗️ Project Structure

```
project-root/
│
├── src/test/java/
│   ├── testCases/
│   │   └── TC001_RegisterUserTest.java
│   │
│   └── Pages/
│       ├── HomePage.java
│       ├── RegisterPage.java
│       └── RegisterSuccessPage.java
│
├── pom.xml (if Maven project)
└── README.md
```

---

## 🧩 Framework Design

This project follows the **Page Object Model (POM)**:

* Each web page has a separate class
* Web elements and actions are maintained inside page classes
* Test logic is separated from UI interactions

---

## 🔥 Future Improvements

* Add negative test cases
* Implement Base Test class
* Add Data-Driven Testing (Excel/JSON)
* Integrate Extent Reports
* Add Logging (Log4j)
* Cross-browser testing

---

## ⭐ Notes

This project is created for **practice and learning purposes** to improve skills in Selenium automation and test framework design.
