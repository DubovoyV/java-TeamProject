package sort;

import collection.CustomList;
import model.Bus;
import strategy.SortStrategy;

import java.util.Comparator;
import java.util.function.ToIntFunction;

public class EvenNumericFieldSortStrategy implements SortStrategy<Bus> {
    private final ToIntFunction<Bus> keyExtractor;
    private final SortStrategy<Bus> baseStrategy;

    public EvenNumericFieldSortStrategy(ToIntFunction<Bus> keyExtractor, SortStrategy<Bus> baseStrategy) {
        this.keyExtractor = keyExtractor;
        this.baseStrategy = baseStrategy;
    }

    @Override
    public void sort(CustomList<Bus> list, Comparator<Bus> comparator) {
        collection.ArrayCustomList<Integer> evenIndices = new collection.ArrayCustomList<>();
        collection.ArrayCustomList<Bus> evens = new collection.ArrayCustomList<>();

        for (int i = 0; i < list.size(); i++) {
            int key = keyExtractor.applyAsInt(list.get(i));
            if (key % 2 == 0) {
                evenIndices.add(i);
                evens.add(list.get(i));
            }
        }

        baseStrategy.sort(evens, comparator);

        for (int i = 0; i < evenIndices.size(); i++) {
            list.set(evenIndices.get(i), evens.get(i));
        }
    }
}
