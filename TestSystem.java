public class TestSystem {
    public static void main(String[] args) {
        System.out.println("--- Starting Automated Tests ---");

        // 1. Test Car Creation
        Car testCar = new Car("T001", "Test Model", 10.0);
        System.out.println("Test 1: Car Object Creation - PASSED");

        // 2. Test Rental Agency Logic
        RentalAgency agency = new RentalAgency();
        Customer testCustomer = new Customer("C001", "Tester");
        agency.addCar(testCar);

        // We changed 'rentCar' to 'processRental' to match the updated Agency class
        boolean success = agency.processRental("T001", testCustomer);

        if (success && !testCar.isAvailable()) {
            System.out.println("Test 2: Rental Logic - PASSED");
        } else {
            System.out.println("Test 2: Rental Logic - FAILED");
        }

        System.out.println("--- All Tests Completed ---");
    }
}