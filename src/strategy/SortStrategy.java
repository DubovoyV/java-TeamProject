package strategy;

import collection.CustomList;

import java.util.Comparator;

public interface SortStrategy<T> {
    void sort(CustomList<T> list, Comparator<T> comparator);
}
