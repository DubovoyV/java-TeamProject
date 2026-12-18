package strategy;

import collection.CustomList;
import model.Bus;

import java.util.Comparator;

public class InsertionSortStrategy implements SortStrategy<Bus> {

    @Override
    public void sort(CustomList<Bus> list, Comparator<Bus> comparator) {
        for (int i = 1; i < list.size(); i++) {
            Bus current = list.get(i);
            int j = i - 1;
            while (j >= 0 && comparator.compare(list.get(j), current) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, current);
        }
    }
}