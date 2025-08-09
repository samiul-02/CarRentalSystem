import java.util.List;
import java.util.Scanner;

public class Customer extends User {

    public Customer(String email, String password) {
        super(email, password);
    }

    @Override
    public void displayMenu(RentalService rentalService) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View Available Cars");
            System.out.println("2. Search and Rent a Car (by Make & Model)");
            System.out.println("3. Return a Car (by Plate Number)");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    List<Car> availableCars = rentalService.getAvailableCars();
                    if (availableCars.isEmpty()) {
                        System.out.println("No cars available.");
                    } else {
                        for (Car car : availableCars) {
                            System.out.println(car + " | Plate: " + car.getLicensePlate());
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter car make: ");
                    String make = scanner.nextLine().trim();
                    System.out.print("Enter car model: ");
                    String model = scanner.nextLine().trim();

                    Car foundCar = rentalService.findCarByMakeModel(make, model);
                    if (foundCar != null && foundCar.isAvailable()) {
                        System.out.println("Car found: " + foundCar + " | Plate: " + foundCar.getLicensePlate());
                        System.out.print("Do you want to rent this car? (yes/no): ");
                        String confirm = scanner.nextLine().trim().toLowerCase();
                        if (confirm.equals("yes")) {
                            if (processPayment(scanner, this.getEmail(), rentalService)) {
                                try {
                                    rentalService.rentCar(foundCar.getLicensePlate());
                                    System.out.println("Car rented successfully.");
                                } catch (Exception e) {
                                    System.out.println(e.getMessage());
                                }
                            } else {
                                System.out.println("Payment failed. Rental cancelled.");
                            }
                        } else {
                            System.out.println("Rental cancelled.");
                        }
                    } else {
                        System.out.println("Car not found or not available.");
                    }
                    break;

                case 3:
                    System.out.print("Enter license plate of the car to return: ");
                    String plate = scanner.nextLine().trim();
                    try {
                        rentalService.returnCar(plate);
                        System.out.println("Car returned successfully.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
    }

    private boolean processPayment(Scanner scanner, String userEmail, RentalService rentalService) {
        System.out.print("Please enter your password to confirm payment: ");
        String inputPassword = scanner.nextLine();

        User user = rentalService.getUserByEmail(userEmail);
        if (user == null || !user.login(userEmail, inputPassword)) {
            System.out.println("Incorrect password. Payment cancelled.");
            return false;
        }

        System.out.println("Select Payment Method:");
        System.out.println("1. bKash");
        System.out.println("2. Nagad");
        System.out.println("3. DBBL");
        System.out.println("4. Card");
        System.out.print("Enter choice: ");
        int payChoice = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        switch (payChoice) {
            case 1:
                System.out.print("Enter bKash number: ");
                String bkashNumber = scanner.nextLine();
                System.out.println("bKash payment successful for number: " + bkashNumber);
                return true;
            case 2:
                System.out.print("Enter Nagad number: ");
                String nagadNumber = scanner.nextLine();
                System.out.println("Nagad payment successful for number: " + nagadNumber);
                return true;
            case 3:
                System.out.print("Enter DBBL account number: ");
                String dbblAccount = scanner.nextLine();
                System.out.println("DBBL payment successful for account: " + dbblAccount);
                return true;
            case 4:
                System.out.print("Enter Card number: ");
                String cardNumber = scanner.nextLine();
                System.out.println("Card payment successful for card: " + cardNumber);
                return true;
            default:
                System.out.println("Invalid payment choice.");
                return false;
        }
    }
}
