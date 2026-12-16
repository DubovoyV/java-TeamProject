package collection;

import model.Bus;

public class ArrayCustomListTest {
    public static void main(String[] args) {
        CustomList<Bus> buses = new ArrayCustomList<>(2);
        System.out.println("Размер коллекции: " + buses.size());
        System.out.println("Коллекция пустая: " + buses.isEmpty());
        System.out.println();

        Bus bus1 = new Bus.Builder()
                .number("А123ВС72")
                .model("PAZ")
                .mileage(145678)
                .build();
        buses.add(bus1);
        System.out.println("Размер коллекции: " + buses.size());
        System.out.println("Коллекция пустая: " + buses.isEmpty());
        System.out.println(buses.get(0));
        System.out.println();

        Bus bus2 = new Bus.Builder()
                .number("М456КТ72")
                .model("MAZ")
                .mileage(5678)
                .build();
        Bus bus3 = new Bus.Builder()
                .number("В789ОР72")
                .model("GAZ")
                .mileage(1478)
                .build();
        buses.add(bus2);
        buses.add(bus3);
        for (Bus bus : buses) {
            System.out.println(bus);
        }
        buses.set(1, bus1);
        System.out.println();

        System.out.println("После замены автобуса:");
        for (Bus bus : buses) {
            System.out.println(bus);
        }

        System.out.println("Размер коллекции: " + buses.size());
        System.out.println("Коллекция пустая: " + buses.isEmpty());
        System.out.println();

        try {
            buses.get(100);
            System.out.println("ОШИБКА: исключение не возникло!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

        try {
            buses.set(-1, bus1);
            System.out.println("ОШИБКА: исключение не возникло!");
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

        try {
            new ArrayCustomList<Bus>(0);
            System.out.println("ОШИБКА: исключение не возникло!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}