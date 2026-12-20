package input;

import collection.CustomList;
import model.Bus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class BusWriter {
    public void appendToFile(Path path, CustomList<Bus> buses) throws IOException {
        Path parent = path.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        List<String> lines = new ArrayList<>(buses.size());
        for (Bus bus : buses) {
            lines.add(bus.getNumber() + ";" + bus.getModel() + ";" + bus.getMileage());
        }

        Files.write(path, lines, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
