/**
 * Демонстрація роботи таксопарка
 */
public class Main {
        public static void main(String[] args) {
                TaxiPark park = new TaxiPark();

                park.addCar(new Sedan("Toyota Camry", 22000, 210, 7.5, 1500));
                park.addCar(new Sedan("Hyundai Accent", 12000, 185, 6.2, 1200));
                park.addCar(new Jeap("Nissan X-Trail", 30000, 200, 9.8, 1800));
                park.addCar(new Hatchback("Volkswagen Golf", 42000, 225, 14.0, 1625));

                System.out.println("Весь автопарк");
                park.getCars().forEach(System.out::println);

                System.out.println("\nЗагальна вартість: " + park.totalPrice());

                System.out.println("\nСортування за витратою: ");
                park.sortByFuelConsumption().forEach(System.out::println);

                System.out.println("\nАвто в діапазоні швидкостей 190-220: ");
                park.findBySpeedRange(190, 220).forEach(System.out::println);
        }
}
