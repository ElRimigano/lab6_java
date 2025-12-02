public class TestLab6 {
    public static void main(String[] args) {

        Lab6_list list = new Lab6_list();

        list.add(new Sedan("Toyota Camry", 22000, 210, 7.5, 1500));
        list.add(new Hatchback("Volkswagen Golf", 42000, 225, 14.0, 1625));
        list.add(new Jeap("Nissan X-Trail", 30000, 200, 9.8, 1800));

        System.out.println("Перевірка size()");
        System.out.println("Розмір: " + list.size());

        System.out.println("\nПеревірка get()");
        System.out.println("Елемент [0]: " + list.get(0));
        System.out.println("Елемент [1]: " + list.get(1));

        System.out.println("\nПеревірка iterator()");
        for (Car car : list) {
            System.out.println(car);
        }

        System.out.println("\nПеревірка remove()");
        list.remove(1);
        for (Car car : list) {
            System.out.println(car);
        }

        System.out.println("\nПеревірка contains()");
        System.out.println(list.contains(new Sedan("Toyota Camry", 22000, 210, 7.5, 1500)));
    }
}
