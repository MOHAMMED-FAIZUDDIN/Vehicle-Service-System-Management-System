import java.util.Scanner;

/**
 * INDIVIDUAL WORK FILE - MEMBER 4
 * Module: Bill Generation
 *
 * Prints the final service bill for each customer.
 */
public class Member4_BillGeneration {

    static Scanner sc = new Scanner(System.in);

    // Print the service bill for every customer
    static void generateBill(String[] customer, String[] vehicle, String[] service,
                             String[] technician, int[] cost, int n) {

        for (int i = 0; i < n; i++) {

            System.out.println("\n===== SERVICE BILL =====");

            System.out.println("Customer: " + customer[i]);
            System.out.println("Vehicle: " + vehicle[i]);
            System.out.println("Service: " + service[i]);
            System.out.println("Technician: " + technician[i]);
            System.out.println("Total Cost: Rs. " + cost[i]);

            System.out.println("========================");
        }
    }

    public static void main(String[] args) {

        System.out.println("MEMBER 4 - BILL GENERATION MODULE");

        System.out.print("Enter number of customers: ");
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Enter a valid number: ");
        }
        int n = sc.nextInt();
        sc.nextLine();

        String[] customer = new String[n];
        String[] vehicle = new String[n];
        String[] service = new String[n];
        String[] technician = new String[n];
        int[] cost = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\n--- Customer " + (i + 1) + " ---");

            System.out.print("Enter customer name: ");
            customer[i] = sc.nextLine();

            System.out.print("Enter vehicle number: ");
            vehicle[i] = sc.nextLine();

            System.out.print("Enter service: ");
            service[i] = sc.nextLine();

            System.out.print("Enter service cost: ");
            while (!sc.hasNextInt()) {
                sc.next();
                System.out.print("Enter a valid cost: ");
            }
            cost[i] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter technician name: ");
            technician[i] = sc.nextLine();
        }

        generateBill(customer, vehicle, service, technician, cost, n);

        sc.close();
    }
}
