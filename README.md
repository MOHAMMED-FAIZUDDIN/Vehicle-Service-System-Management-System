# Vehicle Service System Management System

A Java mini project that manages the day-to-day workflow of a vehicle service
centre. The program registers customers and their vehicles, lets each customer
choose a service, assigns a technician, and finally prints a service bill.

## Team Members and Roles

| Member | Module | Work |
|--------|--------|------|
| Member 1 | Customer Registration | Reads customer name and vehicle number |
| Member 2 (MD Faiz) | Service Selection | Displays the service menu, validates the choice, stores service name and cost |
| Member 3 | Technician Assignment | Assigns a technician to each customer |
| Member 4 | Bill Generation | Prints the final service bill for each customer |

## Member 2 - Service Selection (Completed Work)

Member 2's module is implemented in `selectService()` inside `Main.java` and
is also available as a standalone demo in `Member2_ServiceSelection.java`.

What the completed module does:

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

## Features

- Simple console-based menu-driven program.
- Handles multiple customers in a single run.
- Input validation for service selection (no crash on wrong input).
- Bill shows customer name, vehicle number, service, technician and total cost.

## Repository Structure

```
Vehicle-Service-System-Management-System/
├── Main.java                    # Complete integrated project
├── Member2_ServiceSelection.java # Member 2's module as a standalone demo
├── Sample-Output.txt            # Example run of the program
├── README.md
└── .gitignore
```

## How to Compile and Run

> Requires JDK 8 or later.

```bash
# Compile the complete project
javac Main.java

# Run the complete project
java Main
```

To run Member 2's standalone module:

```bash
javac Member2_ServiceSelection.java
java Member2_ServiceSelection
```

## Sample Output

See [`Sample-Output.txt`](Sample-Output.txt) for a complete example run.
