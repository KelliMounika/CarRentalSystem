import java.util.ArrayList;

public class RentalService {
    private ArrayList<Car> cars = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    public void showAvailableCars() {
        System.out.println("\n--- Available Cars ---");
        for (Car car : cars) {
            if (car.isAvailable()) {
                System.out.println(car);
            }
        }
    }

    public void showAllCars() {
        System.out.println("\n--- All Cars ---");
        for (Car car : cars) {
            System.out.println(car);
        }
    }

    public Car getCarById(int id) {
        for (Car car : cars) {
            if (car.getCarId() == id) {
                return car;
            }
        }
        return null;
    }

    public double rentCar(int carId, int days) {
        Car car = getCarById(carId);
        if (car != null && car.isAvailable()) {
            car.rentCar();
            return car.getPricePerDay() * days;
        }
        return -1;
    }

    public void returnCar(int carId) {
        Car car = getCarById(carId);
        if (car != null) {
            car.returnCar();
        }
    }
}
