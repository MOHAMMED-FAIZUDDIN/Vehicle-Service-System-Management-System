import java.util.Scanner;

/**
 * INDIVIDUAL WORK FILE - MEMBER 2
 * Module: Service Selection (completed & updated)
 *
 * Lets each customer choose a service, validates the input and stores
 * the selected service name along with its cost.
 */
public class Member2_ServiceSelection {

    static Scanner sc = new Scanner(System.in);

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

    // Select service for every customer
    static void selectService(String[] customer, String[] service, int[] cost, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println("\nCustomer: " + customer[i]);
            displayServiceMenu();

            int choice = readServiceChoice();
            service[i] = SERVICE_NAMES[choice - 1];
            cost[i] = SERVICE_COSTS[choice - 1];

            System.out.println("Selected Service: " + service[i] + " (Rs. " + cost[i] + ")");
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
        for (int i = 0; i < n; i++) {
            System.out.println("\nCustomer " + (i + 1));
            System.out.print("Enter customer name: ");
            customer[i] = sc.nextLine();
        }

        String[] service = new String[n];
        int[] cost = new int[n];
        selectService(customer, service, cost, n);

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
