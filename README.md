<div align="center">

# 🚗 Vehicle Rental Management System (OOP CW1)

**A standalone desktop application built with Java & Java Swing demonstrating core Object-Oriented Programming (OOP) principles.**

[![Language](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![UI Framework](https://img.shields.io/badge/UI-Java%20Swing-007396?style=for-the-badge)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![Coursework](https://img.shields.io/badge/NIBM-OOP%20CW1-1F6FEB?style=for-the-badge)](https://github.com/epunmanula/vehicle-rental-java-oop-cw1)
[![Batch](https://img.shields.io/badge/Batch-DSE%2026.2F%20(CODSE262F)-2EA44F?style=for-the-badge)](https://github.com/epunmanula/vehicle-rental-java-oop-cw1)

</div>

---

## Overview

A standalone desktop **Vehicle Rental Management System** built in **Java** using **Java Swing** and core **Object-Oriented Programming (OOP)** principles for the **Object-Oriented Programming (`CW1`)** coursework at the **National Institute of Business Management (NIBM)**.

The system streamlines day-to-day rental operations—managing a multi-category vehicle fleet, registering customers, issuing and returning rentals, calculating category-specific fees, and summarizing revenue—all backed by a clean, layered OOP architecture.

---

## Coursework & Project Details

| Field | Details |
| :--- | :--- |
| **Institution** | National Institute of Business Management (NIBM) — School of Computing and Engineering |
| **Batch** | DSE 26.2F (`CODSE262F`) |
| **Module** | Object-Oriented Programming (`CW1`) |
| **Domain** | Vehicle Rental Management System |
| **Language & UI** | Java (`JDK`) & Java Swing (`javax.swing` / `java.awt`) |
| **Repository** | [`epunmanula/vehicle-rental-java-oop-cw1`](https://github.com/epunmanula/vehicle-rental-java-oop-cw1) |

---

## Key Features

- **Vehicle Fleet Management:** Add, view, filter, and manage rental vehicles (`Car`, `Van`, `Bike`, etc.) along with real-time availability status.
- **Customer & Rental Workflow:** Register customer details, rent available vehicles for a specified number of days, process vehicle returns, and automatically restore fleet availability.
- **Dynamic Rental Cost Calculation:** Calculate rental fees cleanly across different vehicle categories with support for discounts and extra charges.
- **Input Validation & Error Handling:** Validate numeric inputs, required fields, duplicate IDs, and unavailable vehicles with clear user dialogs.
- **Rental Summary & Reporting:** Track active/completed rentals, total bookings, and overall revenue summaries.

---

## Object-Oriented Programming (OOP) Architecture

### OOP Principles Applied

| OOP Concept | How It Is Applied in This Project | Key Classes / Elements |
| :--- | :--- | :--- |
| **Encapsulation** | Marks attributes as `private` and exposes controlled access through `public` getters and setters with validation. | `Vehicle`, `Customer`, `Rental`, model classes |
| **Abstraction** | Hides internal pricing/rental complexity behind abstract base definitions and interfaces. | Abstract `Vehicle` class, `Rentable` interface |
| **Inheritance** | Reuses common vehicle properties and behavior across specialized vehicle types using `extends` and `super(...)`. | `Vehicle` → `Car`, `Van`, `Bike` |
| **Polymorphism** | Uses **Method Overloading** for flexible cost/rate methods and **Method Overriding** with runtime dispatch across vehicle subtypes. | `calculateRentalCost(...)`, `List<Vehicle>` |
| **Association (Aggregation & Composition)** | Models real-world `HAS-A` relationships between customers, rentals, and vehicles. | `Customer`, `Rental`, `Vehicle`, `RentalSystemManager` |
| **`static` & `final`** | Maintains shared counters/constants and protects fixed values/rules where appropriate. | Counters, constants, utility helpers |

### Class Hierarchy & Relationships

```mermaid
classDiagram
    class Rentable {
        <<interface>>
        +calculateRentalCost(int days) double
    }

    class Vehicle {
        <<abstract>>
        -String vehicleId
        -String brand
        -String model
        -double baseRatePerDay
        -boolean available
        +calculateRentalCost(int days)* double
    }

    class Car {
        +calculateRentalCost(int days) double
    }

    class Van {
        +calculateRentalCost(int days) double
    }

    class Bike {
        +calculateRentalCost(int days) double
    }

    class Customer {
        -String customerId
        -String name
        -String contactNumber
    }

    class Rental {
        -String rentalId
        -Vehicle vehicle
        -Customer customer
        -int days
        -double totalCost
        -boolean active
    }

    class RentalSystemManager {
        -List~Vehicle~ vehicles
        -List~Customer~ customers
        -List~Rental~ rentals
    }

    Rentable <|.. Vehicle
    Vehicle <|-- Car
    Vehicle <|-- Van
    Vehicle <|-- Bike
    Rental --> Vehicle : rents
    Rental --> Customer : booked by
    RentalSystemManager o-- Vehicle : manages
    RentalSystemManager o-- Customer : manages
    RentalSystemManager *-- Rental : records
```

---

## Project Structure

```text
vehicle-rental-java-oop-cw1/
├── src/
│   ├── model/        # Domain & OOP hierarchy classes (Vehicle, subclasses, Customer, Rental)
│   ├── service/      # Business logic, management & persistence classes
│   ├── ui/           # Java Swing GUI frames, panels & event handlers
│   └── Main.java     # Application entry point
├── docs/             # UML diagrams, notes & CW1 documentation
├── .gitignore
└── README.md
```

---

## Getting Started

### Prerequisites

- **Java Development Kit (JDK)** 8 or higher (`javac` and `java` available on `PATH`)
- Any Java IDE (**IntelliJ IDEA**, **NetBeans**, **Eclipse**, or **VS Code**) or a terminal

### Run from Terminal

1. **Clone the repository:**

   ```bash
   git clone https://github.com/epunmanula/vehicle-rental-java-oop-cw1.git
   cd vehicle-rental-java-oop-cw1
   ```

2. **Compile the source files:**

   ```powershell
   javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
   ```

   Or on Linux / macOS / Git Bash:

   ```bash
   javac -d out $(find src -name "*.java")
   ```

3. **Launch the application:**

   ```bash
   java -cp out Main
   ```

---

## Typical Workflow

1. **Manage Fleet:** Add vehicles (`Car`, `Van`, `Bike`) with base daily rates or filter existing inventory by type and availability.
2. **Register Customers:** Add customer records with validated identifiers and contact information.
3. **Issue a Rental:** Select an available vehicle and customer, specify rental duration (and optional discounts/charges), and confirm the booking.
4. **Return & Review:** Mark active rentals as returned to make the vehicle available again and review updated booking and revenue totals.

---

## Author

**Epun Manula** — DSE 26.2F (`CODSE262F`), NIBM
GitHub: [@epunmanula](https://github.com/epunmanula)
