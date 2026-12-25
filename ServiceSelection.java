import java.util.Scanner;

/**
 * MEMBER 2 - Service Selection (standalone demo)
 *
 * This module lets each registered customer choose one of four vehicle
 * services. It stores the selected service name and its cost, validates
 * the user's input, and keeps asking until a valid choice (1-4) is given.
 */
public class ServiceSelection {

    static Scanner sc = new Scanner(System.in);

    // Service menu data
    static final String[] SERVICE_NAMES = {
            "General Service",
            "Oil Change",
            "Brake Service",
            "Full Service"
    };

    static final int[] SERVICE_COSTS = {500, 800, 1000, 1500};

    // Display the list of available services with their costs
    static void displayServiceMenu() {
        System.out.println("1. General Service - 500");
        System.out.println("2. Oil Change - 800");
        System.out.println("3. Brake Service - 1000");
        System.out.println("4. Full Service - 1500");
    }

    // Read and validate the customer's choice (accepts only 1 to 4)
    static int readServiceChoice() {
        while (true) {
            System.out.print("Enter choice (1-4): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice. Please enter a number from 1 to 4.");
                sc.next(); // discard the non-integer input
                continue;
            }

            int choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                return choice;
            }

            System.out.println("Invalid choice. Please enter a number from 1 to 4.");
        }
    }

    public static void main(String[] args) {

        System.out.println("MEMBER 2 - SERVICE SELECTION MODULE");

        System.out.print("Enter number of customers: ");
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Enter a valid number: ");
        }
        int n = sc.nextInt();
        sc.nextLine();

        String[] customer = new String[n];
        String[] service = new String[n];
        int[] cost = new int[n];

        // Register customer names for this demo
        for (int i = 0; i < n; i++) {
            System.out.println("\nCustomer " + (i + 1));
            System.out.print("Enter customer name: ");
            customer[i] = sc.nextLine();
        }

        // Select service for each customer
        for (int i = 0; i < n; i++) {
            System.out.println("\nCustomer: " + customer[i]);
            displayServiceMenu();

            int choice = readServiceChoice();
            service[i] = SERVICE_NAMES[choice - 1];
            cost[i] = SERVICE_COSTS[choice - 1];

            System.out.println("Selected Service: " + service[i] + " (Rs. " + cost[i] + ")");
        }

        // Show the service selection summary
        System.out.println("\n===== SERVICE SELECTION SUMMARY =====");
        for (int i = 0; i < n; i++) {
            System.out.println("Customer: " + customer[i]);
            System.out.println("Service: " + service[i]);
            System.out.println("Cost: Rs. " + cost[i]);
            System.out.println("-------------------------------------");
        }

        sc.close();
    }
}
