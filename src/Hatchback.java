/**
 * Хетчбек
 */
public class Hatchback extends Car {

    public Hatchback(String model, double price, double maxSpeed, double fuelConsumption, double weight) {
        super(model, price, maxSpeed, fuelConsumption, weight);
    }

    @Override
    public String getTypeDescription() {
        return "Хетчбек";
    }
}
