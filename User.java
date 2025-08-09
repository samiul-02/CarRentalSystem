public abstract class User {
    private String email;
    private String password;

    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public boolean login(String inputEmail, String inputPassword) {
        return email.equalsIgnoreCase(inputEmail) && password.equals(inputPassword);
    }

    public abstract void displayMenu(RentalService rentalService);
}
