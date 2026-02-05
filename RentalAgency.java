import java.util.ArrayList;
import java.util.List;

public class RentalAgency {
    private List<Car> inventory;

    public RentalAgency() {
        this.inventory = new ArrayList<>();
    }

    public void addCar(Car car) {
        inventory.add(car);
    }

    // This is the method Main.java was missing
    public void displayCars() {
        System.out.println("\n--- Current Fleet ---");
        for (Car car : inventory) {
            System.out.println(car);
        }
    }

    // This is the other method Main.java was missing
    public boolean processRental(String carId, Customer customer) {
        for (Car car : inventory) {
            if (car.getCarId().equalsIgnoreCase(carId)) {
                if (car.isAvailable()) {
                    car.setAvailable(false);
                    System.out.println("\nSUCCESS: " + customer.getName() + " has rented the " + car.getModel());
                    return true;
                } else {
                    System.out.println("\nERROR: That car is already rented.");
                    return false;
                }
            }
        }
        System.out.println("\nERROR: Car ID not found.");
        return false;
    }
}