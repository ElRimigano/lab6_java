/**
 * Позашляховик
 */
public class Jeap extends Car {

    public Jeap(String model, double price, double maxSpeed, double fuelConsumption, double weight) {
        super(model, price, maxSpeed, fuelConsumption, weight);
    }

    @Override
    public String getTypeDescription() {
        return "Позашляховик";
    }
}
