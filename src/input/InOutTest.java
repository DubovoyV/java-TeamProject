package input;

import collection.CustomList;
import model.Bus;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class InOutTest {
    public static void main(String[] args) throws Exception {
        testReadValidFile();
        testReadFileWithInvalidLine();
        testAppend();
        testGenerator();
        testStreamCollector();
        testManualInput();
        System.out.println("Все тесты IoStreamsTest пройдены.");
    }

    private static void testReadValidFile() throws IOException {
        Path file = Files.createTempFile("buses-valid", ".txt");
        Files.writeString(file, "А123ВС77;ЛиАЗ;150000\nВ456ЕК50;ПАЗ;80000\n");
        CustomList<Bus> buses = new BusReader().readFromFile(file);
        assertTrue(buses.size() == 2, "должно быть 2 автобуса");
        assertTrue(buses.get(0).getNumber().equals("А123ВС77"), "номер первого");
        Files.deleteIfExists(file);
    }

    private static void testReadFileWithInvalidLine() throws IOException {
        Path file = Files.createTempFile("buses-invalid", ".txt");
        Files.writeString(file, "А123ВС77;ЛиАЗ;150000\nплохая строка\nВ456ЕК50;ПАЗ;80000\n");
        CustomList<Bus> buses = new BusReader().readFromFile(file);
        assertTrue(buses.size() == 2, "невалидная строка должна быть пропущена");
        Files.deleteIfExists(file);
    }

    private static void testAppend() throws IOException {
        Path file = Files.createTempFile("buses-append", ".txt");
        BusWriter writer = new BusWriter();
        CustomList<Bus> first = new BusCollector().collectFromStream(
                Stream.of(Bus.builder().number("А123ВС77").model("ЛиАЗ").mileage(1000).build()));
        writer.appendToFile(file, first);
        CustomList<Bus> second = new BusCollector().collectFromStream(
                Stream.of(Bus.builder().number("В456ЕК50").model("ПАЗ").mileage(2000).build()));
        writer.appendToFile(file, second);
        List<String> lines = Files.readAllLines(file);
        assertTrue(lines.size() == 2, "после двух append должно быть 2 строки");
        Files.deleteIfExists(file);
    }

    private static void testGenerator() {
        CustomList<Bus> buses = new DataGenerator().generate(50);
        assertTrue(buses.size() == 50, "должно быть 50 автобусов");
        for (Bus bus : buses) {
            assertTrue(bus.getNumber() != null && !bus.getNumber().isEmpty(), "номер не пустой");
        }
    }

    private static void testStreamCollector() {
        CustomList<Bus> buses = new BusCollector().collectFromStream(
                Stream.of(
                        Bus.builder().number("А123ВС77").model("ЛиАЗ").mileage(1000).build(),
                        Bus.builder().number("В456ЕК50").model("ПАЗ").mileage(2000).build()));
        assertTrue(buses.size() == 2, "стрим должен дать 2 элемента");
    }

    private static void testManualInput() {
        // Валидный ввод с первого раза
        Scanner scanner = new Scanner("А123ВС77\nЛиАЗ\n150000\n");
        Bus bus = new BusInput().readBus(scanner);
        assertTrue(bus.getMileage() == 150000, "пробег должен быть 150000");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
