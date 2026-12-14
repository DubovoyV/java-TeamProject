package sort;

import collection.CustomList;
import model.Bus;
import strategy.SortStrategy;

import java.util.Comparator;

public class BubbleSortStrategy implements SortStrategy<Bus> {

    @Override
    public void sort(CustomList<Bus> list, Comparator<Bus> comparator) {
        for (int i = 0; i < list.size() - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < list.size() - 1 - i; j++) {
                if (comparator.compare(list.get(j), list.get(j + 1)) > 0) {
                    Bus temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}
