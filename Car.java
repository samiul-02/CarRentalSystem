public class Car {
    private String make;
    private String model;
    private int year;
    private String licensePlate;
    private boolean isAvailable;

    public Car(String make, String model, int year, String licensePlate) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
        this.isAvailable = true;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rentCar() {
        this.isAvailable = false;
    }

    public void returnCar() {
        this.isAvailable = true;
    }

    @Override
    public String toString() {
        return year + " " + make + " " + model + " - " + (isAvailable ? "Available" : "Not Available");
    }
}
