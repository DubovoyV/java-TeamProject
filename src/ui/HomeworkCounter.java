package ui;

import collection.CustomList;
import model.Bus;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class HomeworkCounter {
    private static final int THREADS = 4;

    public int count(CustomList<Bus> list, Bus target) {
        if (list == null || list.isEmpty()) {
            System.out.println("Количество вхождений: 0");
            return 0;
        }

        int size = list.size();
        int chunk = Math.max(1, (int) Math.ceil((double) size / THREADS));
        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        List<Future<Integer>> futures = new ArrayList<>();

        for (int start = 0; start < size; start += chunk) {
            final int from = start;
            final int to = Math.min(size, start + chunk);
            futures.add(executor.submit(() -> {
                int count = 0;
                for (int i = from; i < to; i++) {
                    if (list.get(i).equals(target)) {
                        count++;
                    }
                }
                return count;
            }));
        }

        int total = 0;
        for (Future<Integer> f : futures) {
            try {
                total += f.get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                executor.shutdownNow();
                throw new RuntimeException("Подсчёт прерван", e);
            } catch (ExecutionException e) {
                executor.shutdownNow();
                throw new RuntimeException("Ошибка в потоке подсчёта", e);
            }
        }

        executor.shutdown();
        System.out.println("Количество вхождений: " + total);
        return total;
    }
}

