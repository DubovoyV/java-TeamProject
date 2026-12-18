package strategy;

import collection.CustomList;
import model.Bus;

import java.util.Comparator;

public class SelectionSortStrategy implements SortStrategy<Bus> {

    @Override
    public void sort(CustomList<Bus> list, Comparator<Bus> comparator) {
        for (int i = 0; i < list.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (comparator.compare(list.get(minIndex), list.get(j)) > 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Bus temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }
}