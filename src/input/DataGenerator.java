package input;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataGenerator {
    private static final String[] MODELS = {"PAZ", "MAZ", "GAZ", "LiAZ", "Neoplan", "MAN", "Ikarus"};

    public static List<String> generateBuses(int count) {
        return generateBuses(count, new Random());
    }

    public static List<String> generateBuses(int count, Random random) {
        if (count < 0) {
            throw new IllegalArgumentException("Число должно быть не отрицательным");
        }

        List<String> lines = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            String number = String.format("%c%03d%c%c%02d",
                    (char) ('A' + random.nextInt(26)),
                    random.nextInt(1000),
                    (char) ('A' + random.nextInt(26)),
                    (char) ('A' + random.nextInt(26)),
                    random.nextInt(100));
            String model = MODELS[random.nextInt(MODELS.length)];
            int mileage = random.nextInt(300001);
            lines.add(number + ";" + model + ";" + mileage);
        }
        return lines;
    }

    public static void writeBuses(Path path, List<String> lines) throws IOException {
        Path parent = path.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public static void main(String[] args) throws Exception {
        int count = args.length > 0 ? Integer.parseInt(args[0]) : 20;
        Path output = args.length > 1 ? Path.of(args[1]) : Path.of("data", "buses.txt");
        writeBuses(output, generateBuses(count));
    }
}
