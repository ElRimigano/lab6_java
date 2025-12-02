/**
 * Седан
 */
public class Sedan extends Car {

    public Sedan(String model, double price, double maxSpeed, double fuelConsumption, double weight) {
        super(model, price, maxSpeed, fuelConsumption, weight);
    }

    @Override
    public String getTypeDescription() {
        return "Седан";
    }
}
