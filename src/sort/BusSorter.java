package sort;

import collection.CustomList;
import model.Bus;
import strategy.SortStrategy;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.function.ToIntFunction;

public class BusSorter {

    public static CustomList<Bus> readFromFile(Path path) throws IOException {
        CustomList<Bus> buses = new collection.ArrayCustomList<>();
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length != 3) {
                    throw new IllegalArgumentException("Не верный формат: " + line);
                }
                String number = parts[0].trim();
                String model = parts[1].trim();
                int mileage = Integer.parseInt(parts[2].trim());
                buses.add(new Bus.Builder().number(number).model(model).mileage(mileage).build());
            }
        }
        return buses;
    }

    public static void sort(CustomList<Bus> list, Comparator<Bus> comparator, SortStrategy<Bus> strategy) {
        strategy.sort(list, comparator);
    }

    public static Comparator<Bus> byNumber() {
        return Comparator.comparing(Bus::getNumber, String.CASE_INSENSITIVE_ORDER);
    }

    public static Comparator<Bus> byModel() {
        return Comparator.comparing(Bus::getModel, String.CASE_INSENSITIVE_ORDER);
    }

    public static Comparator<Bus> byMileage() {
        return Comparator.comparingInt(Bus::getMileage);
    }

    public static Comparator<Bus> byAllFields() {
        return byNumber().thenComparing(byModel()).thenComparingInt(Bus::getMileage);
    }

    public static SortStrategy<Bus> bubbleSortStrategy() {
        return new BubbleSortStrategy();
    }

    public static SortStrategy<Bus> evenNumericFieldSortStrategy(ToIntFunction<Bus> keyExtractor) {
        return new EvenNumericFieldSortStrategy(keyExtractor, bubbleSortStrategy());
    }
}
