package collection;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayCustomList<T> implements CustomList<T> {
    private static final int INITIAL_CAPACITY = 4;
    private Object[] items;
    private int size = 0;

    public ArrayCustomList(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Размер массива не может быть меньше 1");
        }
        items = new Object[initialCapacity];
    }

    public ArrayCustomList() {
        this(INITIAL_CAPACITY);
    }

    @Override
    public void add(T item) {
        if (size == items.length) {
            items = Arrays.copyOf(items, items.length * 2);
        }
        items[size] = item;
        size++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) items[index];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void set(int index, T item) {
        checkIndex(index);
        items[index] = item;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {

            private int cursor = 0;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("Элементы закончились");
                }
                return get(cursor++);
            }
        };
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Недопустимый индекс: " + index + ". Размер коллекции: " + size + ".");
        }
    }
}