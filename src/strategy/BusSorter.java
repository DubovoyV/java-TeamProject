package strategy;

import collection.CustomList;
import model.Bus;

import java.util.Comparator;
import java.util.function.ToIntFunction;

public class BusSorter {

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

    public static SortStrategy<Bus> selectionSortStrategy() {
        return new SelectionSortStrategy();
    }

    public static SortStrategy<Bus> insertionSortStrategy() {
        return new InsertionSortStrategy();
    }

    public static SortStrategy<Bus> evenNumericFieldSortStrategy(ToIntFunction<Bus> keyExtractor) {
        return new EvenNumericFieldSortStrategy(keyExtractor, bubbleSortStrategy());
    }
}
