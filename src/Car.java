/**
 * Абстрактний клас що описує автомобіль
 */
public abstract class Car {
    protected String model;
    protected double price;
    protected double maxSpeed;
    protected double fuelConsumption;
    protected double weight;

    public Car(String model, double price, double maxSpeed, double fuelConsumption, double weight) {
        if (model == null || model.isBlank())
            throw new IllegalArgumentException("Модель не може бути порожньою");
        if (price < 0)
            throw new IllegalArgumentException("Ціна не може бути від'ємною");
        if (maxSpeed <= 0)
            throw new IllegalArgumentException("Швидкість має бути додатною");
        if (fuelConsumption < 0)
            throw new IllegalArgumentException("Витрата палива не може бути від'ємною");
        if (weight <= 0)
            throw new IllegalArgumentException("Вага має бути додатною");

        this.model = model;
        this.price = price;
        this.maxSpeed = maxSpeed;
        this.fuelConsumption = fuelConsumption;
        this.weight = weight;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getFuelConsumption() {
        return fuelConsumption;
    }

    public double getWeight() {
        return weight;
    }

    /**
     * Повертає тип авто
     */
    public abstract String getTypeDescription();

    @Override
    public String toString() {
        return String.format("%s %s: ціна=%.2f, швидкість=%.1f, витрата=%.2f, вага=%.1f",
                getTypeDescription(), model, price, maxSpeed, fuelConsumption, weight);
    }
}
