package ui;

import collection.CustomList;
import input.BusReader;
import input.BusWriter;
import input.DataGenerator;
import model.Bus;
import strategy.BusSorter;

import java.nio.file.Files;
import java.nio.file.Path;

public class UiTest {
    public static void main(String[] args) throws Exception {
        testFullScenario();
        testEvenOdd();
        testConcurrentCount();
        System.out.println("Все ui тесты пройдены.");
    }

    private static void testFullScenario() throws Exception {
        CustomList<Bus> buses = new DataGenerator().generate(100);
        assertTrue(buses.size() == 100, "сгенерировано 100");

        BusSorter.bubbleSortStrategy().sort(buses, BusSorter.byMileage());

        Path file = Files.createTempFile("integration", ".txt");
        new BusWriter().appendToFile(file, buses);

        CustomList<Bus> loaded = new BusReader().readFromFile(file);
        assertTrue(loaded.size() == 100, "после записи/чтения должно быть 100");

        Files.deleteIfExists(file);
    }

    private static void testEvenOdd() {
        CustomList<Bus> buses = new DataGenerator().generate(10);
        int[] oddPositionsBefore = new int[10];
        for (int i = 0; i < buses.size(); i++) {
            if (buses.get(i).getMileage() % 2 != 0) {
                oddPositionsBefore[i] = buses.get(i).getMileage();
            }
        }

        BusSorter.evenNumericFieldSortStrategy(Bus::getMileage)
                .sort(buses, BusSorter.byMileage());

        for (int i = 0; i < buses.size(); i++) {
            if (buses.get(i).getMileage() % 2 != 0) {
                assertTrue(buses.get(i).getMileage() == oddPositionsBefore[i],
                        "нечётный на позиции " + i + " должен остаться на месте");
            }
        }
    }

    private static void testConcurrentCount() {
        CustomList<Bus> buses = new DataGenerator().generate(1000);
        Bus target = buses.get(0);

        int concurrent = new HomeworkCounter().count(buses, target);

        int single = 0;
        for (Bus b : buses) {
            if (b.equals(target)) {
                single++;
            }
        }
        assertTrue(concurrent == single,
                "многопоточный подсчёт (" + concurrent + ") == однопоточный (" + single + ")");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
