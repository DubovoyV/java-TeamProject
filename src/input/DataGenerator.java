package input;

import collection.ArrayCustomList;
import collection.CustomList;
import model.Bus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

public class DataGenerator {
    private static final char[] ALLOWED_LETTERS = {'А', 'В', 'Е', 'К', 'М', 'Н', 'О', 'Р', 'С', 'Т', 'У', 'Х'};
    private static final String[] MODELS = {"PAZ", "MAZ", "GAZ", "LiAZ", "Neoplan", "MAN", "Ikarus"};
    private static final int MILEAGE_MAX = 10000000;
    private final Random random;

    public DataGenerator() {
        this(new Random());
    }

    public DataGenerator(Random random) {
        this.random = random;
    }

    public CustomList<Bus> generate(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным: " + count);
        }
        CustomList<Bus> result = new ArrayCustomList<>();
        IntStream.range(0, count)
                .mapToObj(i -> Bus.builder()
                        .number(randomNumber())
                        .model(randomModel())
                        .mileage(random.nextInt(MILEAGE_MAX + 1))
                        .build())
                .forEach(result::add);
        return result;
    }

    private String randomNumber() {
        // Формат: буква, 3 цифры, 2 буквы, 2 цифры. Пример: А123ВС77
        return String.format("%c%03d%c%c%02d",
                randomLetter(),
                random.nextInt(1000),
                randomLetter(),
                randomLetter(),
                random.nextInt(100));
    }

    private char randomLetter() {
        return ALLOWED_LETTERS[random.nextInt(ALLOWED_LETTERS.length)];
    }

    private String randomModel() {
        return MODELS[random.nextInt(MODELS.length)];
    }

}
