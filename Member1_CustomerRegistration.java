import java.util.Scanner;

/**
 * INDIVIDUAL WORK FILE - MEMBER 1
 * Module: Customer Registration
 *
 * Reads each customer's name and vehicle number and stores them.
 */
public class Member1_CustomerRegistration {

    static Scanner sc = new Scanner(System.in);

    // Register customer name and vehicle number for all customers
    static void registerCustomer(String[] customer, String[] vehicle, int n) {

        for (int i = 0; i < n; i++) {

            System.out.println("\nCustomer " + (i + 1));

            System.out.print("Enter customer name: ");
            customer[i] = sc.nextLine();

            System.out.print("Enter vehicle number: ");
            vehicle[i] = sc.nextLine();
        }
    }

    public static void main(String[] args) {

        System.out.println("MEMBER 1 - CUSTOMER REGISTRATION MODULE");

        System.out.print("Enter number of customers: ");
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Enter a valid number: ");
        }
        int n = sc.nextInt();
        sc.nextLine();

        String[] customer = new String[n];
        String[] vehicle = new String[n];

        registerCustomer(customer, vehicle, n);

        System.out.println("\n===== REGISTERED CUSTOMERS =====");
        for (int i = 0; i < n; i++) {
            System.out.println("Customer " + (i + 1) + ": " + customer[i]
                    + " | Vehicle: " + vehicle[i]);
        }

        sc.close();
    }
}