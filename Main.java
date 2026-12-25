import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String[] customer, vehicle, service, technician;
    static int[] cost;
    static int n;

    // MEMBER 1: Customer Registration
    static void registerCustomer() {

        for (int i = 0; i < n; i++) {

            System.out.println("\nCustomer " + (i + 1));

            System.out.print("Enter customer name: ");
            customer[i] = sc.nextLine();

            System.out.print("Enter vehicle number: ");
            vehicle[i] = sc.nextLine();
        }
    }

    // MEMBER 2: Service Selection
    static void displayServiceMenu() {

        System.out.println("1. General Service - 500");
        System.out.println("2. Oil Change - 800");
        System.out.println("3. Brake Service - 1000");
        System.out.println("4. Full Service - 1500");
    }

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

    static void selectService() {

        for (int i = 0; i < n; i++) {

            System.out.println("\nCustomer: " + customer[i]);

            displayServiceMenu();

            int choice = readServiceChoice();

            if (choice == 1) {
                service[i] = "General Service";
                cost[i] = 500;
            }
            else if (choice == 2) {
                service[i] = "Oil Change";
                cost[i] = 800;
            }
            else if (choice == 3) {
                service[i] = "Brake Service";
                cost[i] = 1000;
            }
            else if (choice == 4) {
                service[i] = "Full Service";
                cost[i] = 1500;
            }

            System.out.println("Selected Service: " + service[i] + " (Rs. " + cost[i] + ")");
        }
    }

    // MEMBER 3: Technician Assignment
    static void assignTechnician() {

        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nCustomer: " + customer[i]);

            System.out.print("Enter technician name: ");
            technician[i] = sc.nextLine();
        }
    }

    // MEMBER 4: Bill Generation
    static void generateBill() {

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

    // MAIN METHOD
    public static void main(String[] args) {

        System.out.println("VEHICLE SERVICE MANAGEMENT SYSTEM");

        System.out.print("Enter number of customers: ");
        n = sc.nextInt();
        sc.nextLine();

        customer = new String[n];
        vehicle = new String[n];
        service = new String[n];
        technician = new String[n];
        cost = new int[n];

        registerCustomer();
        selectService();
        assignTechnician();
        generateBill();

        sc.close();
    }
}
