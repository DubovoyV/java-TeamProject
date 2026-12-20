package input;

import collection.ArrayCustomList;
import collection.CustomList;
import model.Bus;
import validation.ValidationException;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BusReader {

    public CustomList<Bus> readFromFile(Path path) throws IOException {
        CustomList<Bus> buses = new ArrayCustomList<>();
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                try {
                    String[] parts = line.split(";");
                    if (parts.length != 3) {
                        System.out.println("Пропущена строка " + lineNumber + " (не 3 поля): " + line);
                        continue;
                    }
                    String number = parts[0].trim();
                    String model = parts[1].trim();
                    int mileage = Integer.parseInt(parts[2].trim());
                    buses.add(Bus.builder()
                            .number(number)
                            .model(model)
                            .mileage(mileage)
                            .build());
                } catch (NumberFormatException | ValidationException e) {
                    System.out.println("Пропущена строка " + lineNumber + ": '" + line
                            + "' (" + e.getMessage() + ")");
                }
            }
        }
        return buses;
    }
}

