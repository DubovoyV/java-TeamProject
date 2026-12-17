package input;

import collection.CustomList;
import model.Bus;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Reader {
    public static CustomList<Bus> readFromFile(Path path) throws IOException {
        CustomList<Bus> buses = new collection.ArrayCustomList<>();
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length != 3) {
                    throw new IllegalArgumentException("Не верный формат: " + line);
                }
                String number = parts[0].trim();
                String model = parts[1].trim();
                int mileage = Integer.parseInt(parts[2].trim());
                buses.add(new Bus.Builder().number(number).model(model).mileage(mileage).build());
            }
        }
        return buses;
    }
}
