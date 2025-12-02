import java.util.*;
import java.util.stream.Collectors;

/**
 * Таксопарк з можливістю додавання, сортування та пошуку
 */
public class TaxiPark {
    private List<Car> cars = new Lab6_list();

    public void addCar(Car c) {
        if (c == null)
            throw new IllegalArgumentException("Авто не може бути null");
        cars.add(c);
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    /**
     * Повертає загальну вартість автопарку
     */
    public double totalPrice() {
        return cars.stream().mapToDouble(Car::getPrice).sum();
    }

    /**
     * Сортує авто за витратами палива
     */
    public List<Car> sortByFuelConsumption() {
        return cars.stream()
                .sorted(Comparator.comparingDouble(Car::getFuelConsumption))
                .collect(Collectors.toList());
    }

    /**
     * Пошук за діапазоном максимальної швидкості
     */
    public List<Car> findBySpeedRange(double min, double max) {
        if (min < 0 || max < 0)
            throw new IllegalArgumentException("Швидкість не може бути від'ємною");
        if (min > max)
            throw new IllegalArgumentException("Мінімум > максимум");

        return cars.stream()
                .filter(c -> c.getMaxSpeed() >= min && c.getMaxSpeed() <= max)
                .toList();
    }
}
