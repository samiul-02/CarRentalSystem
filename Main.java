import java.util.Scanner;

class CarRentalSystem {
    private static RentalService rentalService = new RentalService();

    public static void main(String[] args) {
        // Register admin users
        rentalService.registerUser(new Admin("samiul452@gmail.com", "shs452"));
        rentalService.registerUser(new Admin("shuvo578@gmail.com", "mhs578"));
        rentalService.registerUser(new Admin("raisa291@gmail.com", "nfr291"));
        rentalService.registerUser(new Admin("shadeed275@gmail.com", "mhs275"));

        rentalService.addCar(new Car("BMW", "5 Series", 2023, "BMW123"));
        rentalService.addCar(new Car("Tesla", "Model S Plaid", 2024, "TSLA001"));
        rentalService.addCar(new Car("Audi", "A6 Prestige", 2022, "AUDI789"));
        rentalService.addCar(new Car("Mercedes", "C-Class AMG", 2023, "MRDS456"));
        rentalService.addCar(new Car("Lexus", "RX 500h", 2022, "LEX123"));

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. User Login");
            System.out.println("2. Admin Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter email: ");
                String email = scanner.nextLine();
                System.out.print("Enter password: ");
                String password = scanner.nextLine();

                if (rentalService.authenticateUser(email, password)) {
                    User user = rentalService.getUserByEmail(email);
                    if (user != null) {
                        user.displayMenu(rentalService);
                    } else {
                        System.out.println("User retrieval error.");
                    }
                } else {
                    System.out.println("Invalid login credentials.");
                    System.out.print("Do you want to sign up? (yes/no): ");
                    String signupChoice = scanner.nextLine();
                    if (signupChoice.equalsIgnoreCase("yes")) {
                        System.out.print("Enter new email: ");
                        String newEmail = scanner.nextLine();
                        System.out.print("Enter new password: ");
                        String newPassword = scanner.nextLine();

                        User newUser = new Customer(newEmail, newPassword);
                        rentalService.registerUser(newUser);
                        System.out.println("Sign up successful! You can now log in.");
                    }
                }
            } else if (choice == 2) {
                System.out.print("Enter admin email: ");
                String email = scanner.nextLine();
                System.out.print("Enter admin password: ");
                String password = scanner.nextLine();

                if (rentalService.authenticateUser(email, password)) {
                    User user = rentalService.getUserByEmail(email);
                    if (user instanceof Admin) {
                        user.displayMenu(rentalService);
                    } else {
                        System.out.println("Access denied. Not an admin user.");
                    }
                } else {
                    System.out.println("Invalid admin credentials.");
                }
            }

        } while (choice != 3);

        scanner.close();
        System.out.println("Exiting system. Allah Hafez!");
    }
}
