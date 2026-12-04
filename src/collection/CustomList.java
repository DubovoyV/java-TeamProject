package collection;

public interface CustomList<T> extends Iterable<T> {
    void add(T item);
    T get(int index);
    int size();
    void set(int index, T item);
    boolean isEmpty();
}
