package ui;

import collection.CustomList;
import input.BusInput;
import input.BusReader;
import input.BusWriter;
import input.DataGenerator;
import model.Bus;
import strategy.BusSorter;
import strategy.SortStrategy;
import validation.ValidationException;

import java.nio.file.Path;
import java.util.Comparator;
import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private CustomList<Bus> buses;
    private final BusReader reader = new BusReader();
    private final BusWriter writer = new BusWriter();
    private final DataGenerator generator = new DataGenerator();
    private final BusInput manualInput = new BusInput();
    private final HomeworkCounter counter = new HomeworkCounter();

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> fillFromFile();
                    case "2" -> fillRandom();
                    case "3" -> fillManual();
                    case "4" -> show();
                    case "5" -> sortMenu();
                    case "6" -> evenOddSort();
                    case "7" -> writeToFile();
                    case "8" -> countOccurrences();
                    case "0" -> running = false;
                    default -> System.out.println("Неверный пункт меню. Попробуйте снова.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        System.out.println("Выход из программы.");
    }

    private void printMenu() {
        System.out.println("""
                === Bus Sorter ===
                1. Заполнить из файла
                2. Заполнить рандомом
                3. Заполнить вручную
                4. Показать коллекцию
                5. Отсортировать
                6. Чёт/нечет сортировка (ДЗ №1)
                7. Записать в файл (append)
                8. Подсчитать вхождения N (ДЗ №4)
                0. Выход
                """);
    }

    private void fillFromFile() throws Exception {
        System.out.print("Путь к файлу: ");
        Path path = Path.of(scanner.nextLine().trim());
        buses = reader.readFromFile(path);
        System.out.println("Загружено: " + buses.size());
    }

    private void fillRandom() {
        System.out.print("Длина: ");
        int count = readInt();
        buses = generator.generate(count);
        System.out.println("Сгенерировано: " + buses.size());
    }

    private void fillManual() {
        System.out.print("Длина: ");
        int count = readInt();
        buses = manualInput.readMany(scanner, count);
        System.out.println("Введено: " + buses.size());
    }

    private void show() {
        if (buses == null || buses.isEmpty()) {
            System.out.println("Коллекция пуста.");
            return;
        }
        for (Bus b : buses) {
            System.out.println(b);
        }
    }

    private void sortMenu() {
        if (buses == null || buses.isEmpty()) {
            System.out.println("Сначала заполните коллекцию.");
            return;
        }
        System.out.print("Поле (1-номер, 2-модель, 3-пробег): ");
        String field = scanner.nextLine().trim();
        Comparator<Bus> comparator = switch (field) {
            case "1" -> BusSorter.byNumber();
            case "2" -> BusSorter.byModel();
            case "3" -> BusSorter.byMileage();
            default -> null;
        };
        if (comparator == null) {
            System.out.println("Неверное поле.");
            return;
        }

        System.out.print("Алгоритм (1-пузырёк, 2-вставки, 3-выборка): ");
        String algo = scanner.nextLine().trim();
        SortStrategy<Bus> strategy = switch (algo) {
            case "1" -> BusSorter.bubbleSortStrategy();
            case "2" -> BusSorter.insertionSortStrategy();
            case "3" -> BusSorter.selectionSortStrategy();
            default -> null;
        };
        if (strategy == null) {
            System.out.println("Неверный алгоритм.");
            return;
        }

        strategy.sort(buses, comparator);
        System.out.println("Отсортировано.");
    }

    private void evenOddSort() {
        if (buses == null || buses.isEmpty()) {
            System.out.println("Сначала заполните коллекцию.");
            return;
        }
        SortStrategy<Bus> strategy = BusSorter.evenNumericFieldSortStrategy(Bus::getMileage);
        strategy.sort(buses, BusSorter.byMileage());
        System.out.println("Чёт/нечет сортировка выполнена.");
    }

    private void writeToFile() throws Exception {
        if (buses == null || buses.isEmpty()) {
            System.out.println("Сначала заполните коллекцию.");
            return;
        }
        System.out.print("Путь к файлу: ");
        Path path = Path.of(scanner.nextLine().trim());
        writer.appendToFile(path, buses);
        System.out.println("Записано: " + buses.size());
    }

    private void countOccurrences() {
        if (buses == null || buses.isEmpty()) {
            System.out.println("Сначала заполните коллекцию.");
            return;
        }
        System.out.print("Номер искомого автобуса: ");
        String number = scanner.nextLine().trim();
        System.out.print("Модель: ");
        String model = scanner.nextLine().trim();
        System.out.print("Пробег: ");
        int mileage = readInt();

        try {
            Bus target = Bus.builder().number(number).model(model).mileage(mileage).build();
            counter.count(buses, target);
        } catch (ValidationException e) {
            System.out.println("Невалидные данные: " + e.getMessage());
        }
    }

    private int readInt() {
        while (true) {
            String s = scanner.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }
}
