import collection.ArrayCustomList;
import collection.CustomList;
import model.Bus;
import sort.BubbleSortStrategy;
import sort.BusSorter;
import sort.EvenNumericFieldSortStrategy;
import strategy.SortStrategy;

import java.nio.file.Path;

public class Main {

    private static void printBuses(String title, CustomList<Bus> buses) {
        System.out.println(title);
        for (Bus bus : buses) {
            System.out.println(bus);
        }
        System.out.println();
    }

    private static CustomList<Bus> copy(CustomList<Bus> source) {
        CustomList<Bus> result = new ArrayCustomList<>();
        for (Bus bus : source) {
            result.add(bus);
        }
        return result;
    }

    public static void main(String[] args) throws Exception {
        Path dataFile = Path.of("data", "buses.txt");
        CustomList<Bus> original = BusSorter.readFromFile(dataFile);
        printBuses("Изначальный список:", original);

        SortStrategy<Bus> bubble = BusSorter.bubbleSortStrategy();

        CustomList<Bus> byNumber = copy(original);
        BusSorter.sort(byNumber, BusSorter.byNumber(), bubble);
        printBuses("Сортировка по номерам (BubbleSort):", byNumber);

        CustomList<Bus> byModel = copy(original);
        BusSorter.sort(byModel, BusSorter.byModel(), bubble);
        printBuses("Сортировка по моделям (BubbleSort):", byModel);

        CustomList<Bus> byMileage = copy(original);
        BusSorter.sort(byMileage, BusSorter.byMileage(), bubble);
        printBuses("Сортировка по пробегу (BubbleSort):", byMileage);

        CustomList<Bus> byAll = copy(original);
        BusSorter.sort(byAll, BusSorter.byAllFields(), bubble);
        printBuses("Сортировка по всем полям (BubbleSort):", byAll);

        SortStrategy<Bus> evenMileageStrategy = BusSorter.evenNumericFieldSortStrategy(Bus::getMileage);
        CustomList<Bus> evenMileageSorted = copy(original);
        BusSorter.sort(evenMileageSorted, BusSorter.byMileage(), evenMileageStrategy);
        printBuses("Доп. сортировка по пробегу: четные по возрастанию, нечетные на местах:", evenMileageSorted);
    }
}
