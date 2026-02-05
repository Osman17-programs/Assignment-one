import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Start with Login
        if (!LoginSystem.authenticate()) {
            System.out.println("Access Denied. Exiting...");
            System.exit(0);
        }

        Scanner scanner = new Scanner(System.in);
        RentalAgency agency = new RentalAgency();

        // Seed data
        agency.addCar(new Car("C001", "Toyota Camry", 50.0));
        agency.addCar(new Car("C002", "Honda Civic", 45.0));
        agency.addCar(new Car("C003", "Ford Mustang", 120.0));

        System.out.print("Please enter your name: ");
        String custName = scanner.nextLine();
        Customer currentCustomer = new Customer("CUST01", custName);

        boolean running = true;
        while (running) {
            System.out.println("\n===== CAR RENTAL SYSTEM =====");
            System.out.println("1. View Available Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    agency.displayCars();
                    break;
                case "2":
                    System.out.print("Enter Car ID to rent: ");
                    String id = scanner.nextLine();
                    agency.processRental(id, currentCustomer);
                    break;
                case "3":
                    running = false;
                    System.out.println("Logging out. Goodbye, " + custName + "!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }
}