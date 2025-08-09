import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private List<Car> cars;
    private List<User> users;

    public RentalService() {
        cars = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public List<Car> getAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.isAvailable()) {
                availableCars.add(car);
            }
        }
        return availableCars;
    }

    public List<Car> getAllCars() {
        return new ArrayList<>(cars);
    }

    public void rentCar(String licensePlate) throws Exception {
        for (Car car : cars) {
            if (car.getLicensePlate().equalsIgnoreCase(licensePlate)) {
                if (car.isAvailable()) {
                    car.rentCar();
                    return;
                } else {
                    throw new Exception("Car is currently not available.");
                }
            }
        }
        throw new Exception("Car with plate " + licensePlate + " not found.");
    }

    public void returnCar(String licensePlate) throws Exception {
        for (Car car : cars) {
            if (car.getLicensePlate().equalsIgnoreCase(licensePlate)) {
                if (!car.isAvailable()) {
                    car.returnCar();
                    return;
                } else {
                    throw new Exception("Car is already available; cannot return.");
                }
            }
        }
        throw new Exception("Car with plate " + licensePlate + " not found.");
    }

    public void removeCar(String licensePlate) {
        boolean removed = cars.removeIf(c -> c.getLicensePlate().equalsIgnoreCase(licensePlate));
        if (removed) {
            System.out.println("Car removed successfully.");
        } else {
            System.out.println("Car with plate " + licensePlate + " not found.");
        }
    }

    public void registerUser(User user) {
        users.add(user);
    }

    public boolean authenticateUser(String email, String password) {
        for (User user : users) {
            if (user.login(email, password)) {
                return true;
            }
        }
        return false;
    }

    public User getUserByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    public Car findCarByMakeModel(String make, String model) {
        for (Car car : cars) {
            if (car.getMake().equalsIgnoreCase(make) && car.getModel().equalsIgnoreCase(model)) {
                return car;
            }
        }
        return null;
    }
}
