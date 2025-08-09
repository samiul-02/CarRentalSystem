import java.util.List;
import java.util.Scanner;

public class Admin extends User {

    public Admin(String email, String password) {
        super(email, password);
    }

    @Override
    public void displayMenu(RentalService rentalService) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View All Cars");
            System.out.println("2. Add New Car");
            System.out.println("3. Remove Car");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    List<Car> allCars = rentalService.getAllCars();
                    if (allCars.isEmpty()) {
                        System.out.println("No cars in the system.");
                    } else {
                        for (Car car : allCars) {
                            System.out.println(car + " | Plate: " + car.getLicensePlate());
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter car make: ");
                    String make = scanner.nextLine();
                    System.out.print("Enter car model: ");
                    String model = scanner.nextLine();
                    System.out.print("Enter car year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine(); // clear newline
                    System.out.print("Enter license plate: ");
                    String licensePlate = scanner.nextLine();

                    Car newCar = new Car(make, model, year, licensePlate);
                    rentalService.addCar(newCar);
                    System.out.println("Car added successfully.");
                    break;

                case 3:
                    System.out.print("Enter license plate of the car to remove: ");
                    String plate = scanner.nextLine();
                    rentalService.removeCar(plate);
                    break;

                case 4:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
    }
}
