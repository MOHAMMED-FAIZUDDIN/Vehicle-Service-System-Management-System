import java.util.Scanner;

/**
 * INDIVIDUAL WORK FILE - MEMBER 3
 * Module: Technician Assignment
 *
 * Assigns a technician to each customer.
 */
public class Member3_TechnicianAssignment {

    static Scanner sc = new Scanner(System.in);

    // Assign a technician to every customer
    static void assignTechnician(String[] customer, String[] technician, int n) {

        for (int i = 0; i < n; i++) {

            System.out.println("\nCustomer: " + customer[i]);

            System.out.print("Enter technician name: ");
            technician[i] = sc.nextLine();
        }
    }

    public static void main(String[] args) {

        System.out.println("MEMBER 3 - TECHNICIAN ASSIGNMENT MODULE");

        System.out.print("Enter number of customers: ");
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Enter a valid number: ");
        }
        int n = sc.nextInt();
        sc.nextLine();

        // Customer names are needed to assign technicians
        String[] customer = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nCustomer " + (i + 1));
            System.out.print("Enter customer name: ");
            customer[i] = sc.nextLine();
        }

        String[] technician = new String[n];
        assignTechnician(customer, technician, n);

        System.out.println("\n===== TECHNICIAN ASSIGNMENT SUMMARY =====");
        for (int i = 0; i < n; i++) {
            System.out.println("Customer: " + customer[i]
                    + " -> Technician: " + technician[i]);
        }

        sc.close();
    }
}