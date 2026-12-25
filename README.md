# Vehicle Service System Management System

A console-based **Java mini project** that manages the daily workflow of a
vehicle service centre. The program registers customers and their vehicles,
lets each customer choose a service, assigns a technician, and finally
generates a service bill.

---

## Project Idea

Vehicle service centres handle many customers every day. Staff need to record
which vehicle came in, what service the customer wants, which technician is
handling the job, and how much the customer has to pay. This project
automates that complete process in a single menu-driven Java program.

The system stores all details in arrays for `n` customers and processes them
in four stages:

1. Register the customer and vehicle number.
2. Select a service and its cost.
3. Assign a technician.
4. Print the service bill.

---

## Objectives

- To build a simple, menu-driven console application in Java.
- To store and manage customer, vehicle, service, technician and cost details.
- To validate user input while selecting a service.
- To generate a clear service bill for every customer.
- To demonstrate teamwork by dividing the project into four modules.

---

## Features

- Console-based, easy-to-use menu-driven program.
- Handles multiple customers in a single run.
- Four predefined services with fixed prices.
- Input validation for service selection (handles wrong numbers and
  non-numeric input without crashing).
- Displays a confirmation message after each service selection.
- Prints a complete service bill for each customer.
- Each member's module is also provided as a separate standalone `.java` file.

---

## Team Members and Work Contribution

| Member | GitHub Username | Module | Contribution |
|--------|-----------------|--------|--------------|
| Member 1 | @Barath07-hub | Customer Registration | Implemented `registerCustomer()` in `Main.java`. Reads each customer's name and vehicle number and stores them. Standalone work file: `Member1_CustomerRegistration.java` (upload pending). |
| Member 2 | @MOHAMMED-FAIZUDDIN | Service Selection | Implemented the completed `selectService()` with `displayServiceMenu()` and `readServiceChoice()` in `Main.java`. Displays the service menu with prices, validates the choice (rejects out-of-range and non-numeric input), stores the selected service and cost, and shows a confirmation. Standalone work file: `Member2_ServiceSelection.java`. |
| Member 3 | @ksivakesava8 | Technician Assignment | Implemented `assignTechnician()` in `Main.java`. Assigns a technician to each customer. Standalone work file: `Member3_TechnicianAssignment.java`. |
| Member 4 | @naaf13 | Bill Generation | Implemented `generateBill()` in `Main.java`. Prints the final service bill with customer, vehicle, service, technician and total cost. Standalone work file: `Member4_BillGeneration.java`. |

### Member 2 - Service Selection (Completed Work)

Member 2's module is implemented in `selectService()` inside `Main.java` and
is also available as a standalone demo in `Member2_ServiceSelection.java`.

What the module does:

- Displays the four available services with their prices:
  - General Service - Rs. 500
  - Oil Change - Rs. 800
  - Brake Service - Rs. 1000
  - Full Service - Rs. 1500
- Reads the customer's choice and validates it.
- Rejects out-of-range numbers (for example `0` or `5`) and non-numeric input,
  then asks again until a valid choice from `1` to `4` is entered.
- Stores the selected service name and its cost for that customer.
- Shows a confirmation message after each selection.

---

## Services and Prices

| Choice | Service | Cost (Rs.) |
|--------|---------|------------|
| 1 | General Service | 500 |
| 2 | Oil Change | 800 |
| 3 | Brake Service | 1000 |
| 4 | Full Service | 1500 |

---

## Program Workflow

```
Start
  |
  v
Enter number of customers
  |
  v
Member 1: Register customer name and vehicle number
  |
  v
Member 2: Display service menu -> read and validate choice -> store service and cost
  |
  v
Member 3: Assign technician to each customer
  |
  v
Member 4: Generate service bill for each customer
  |
  v
End
```

---

## Repository Structure

```
Vehicle-Service-System-Management-System/
├── Main.java                        # Complete integrated project (all 4 modules)
├── Member2_ServiceSelection.java    # Member 2 - Service Selection (standalone)
├── Member3_TechnicianAssignment.java# Member 3 - Technician Assignment (standalone)
├── Member4_BillGeneration.java      # Member 4 - Bill Generation (standalone)
├── Sample-Output.txt                # Example run of the program
├── README.md                        # Project documentation
└── .gitignore                       # Ignored Java build files
```

Member 1's standalone file `Member1_CustomerRegistration.java` is part of the
individual work files and will appear here once Member 1 uploads it.

---

## How to Compile and Run

> Requires JDK 8 or later.

### Complete integrated project

```bash
javac Main.java
java Main
```

### Member 2 standalone module

```bash
javac Member2_ServiceSelection.java
java Member2_ServiceSelection
```

### Member 3 standalone module

```bash
javac Member3_TechnicianAssignment.java
java Member3_TechnicianAssignment
```

### Member 4 standalone module

```bash
javac Member4_BillGeneration.java
java Member4_BillGeneration
```

Member 1's standalone file `Member1_CustomerRegistration.java` is provided
with the individual work files and runs the same way.

---

## Sample Output

See [`Sample-Output.txt`](Sample-Output.txt) for a complete example run of
the integrated program.

---

## Future Scope

- Store records permanently using files or a database (JDBC/MySQL).
- Add a graphical user interface (Java Swing/JavaFX).
- Add customer login and admin login.
- Generate printable bills and track service history per vehicle.
- Add more services, offers and technician availability.
