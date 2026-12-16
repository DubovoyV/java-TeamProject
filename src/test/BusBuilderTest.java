package test;

import model.Bus;
import validation.ValidationException;

public class BusBuilderTest {

    public static void main(String[] args) {
        testValidBuild();
        testInvalidNumber();
        testEmptyModel();
        testNegativeMileage();
        testTooLargeMileage();
        testEqualsAndHashCode();
        System.out.println("Все тесты BusBuilderTest пройдены.");
    }

    private static void testValidBuild() {
        Bus bus = Bus.builder()
                .number("А123ВС77")
                .model("ЛиАЗ-5292")
                .mileage(150000)
                .build();
        assertTrue(bus.getNumber().equals("А123ВС77"), "номер должен совпасть");
        assertTrue(bus.getModel().equals("ЛиАЗ-5292"), "модель должна совпасть");
        assertTrue(bus.getMileage() == 150000, "пробег должен совпасть");
    }

    private static void testInvalidNumber() {
        expectValidationException(() -> Bus.builder()
                .number("xxx")
                .model("ЛиАЗ")
                .mileage(1000)
                .build(), "невалидный номер должен кинуть исключение");
    }

    private static void testEmptyModel() {
        expectValidationException(() -> Bus.builder()
                .number("А123ВС77")
                .model("")
                .mileage(1000)
                .build(), "пустая модель должна кинуть исключение");
    }

    private static void testNegativeMileage() {
        expectValidationException(() -> Bus.builder()
                .number("А123ВС77")
                .model("ЛиАЗ")
                .mileage(-1)
                .build(), "отрицательный пробег должен кинуть исключение");
    }

    private static void testTooLargeMileage() {
        expectValidationException(() -> Bus.builder()
                .number("А123ВС77")
                .model("ЛиАЗ")
                .mileage(10_000_001)
                .build(), "слишком большой пробег должен кинуть исключение");
    }

    private static void testEqualsAndHashCode() {
        Bus b1 = Bus.builder().number("А123ВС77").model("ЛиАЗ").mileage(1000).build();
        Bus b2 = Bus.builder().number("А123ВС77").model("ЛиАЗ").mileage(1000).build();
        Bus b3 = Bus.builder().number("В456ЕК50").model("ЛиАЗ").mileage(1000).build();
        assertTrue(b1.equals(b2), "одинаковые Bus должны быть равны");
        assertTrue(b1.hashCode() == b2.hashCode(), "hashCode одинаковых Bus должен совпасть");
        assertTrue(!b1.equals(b3), "разные Bus не должны быть равны");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void expectValidationException(Runnable action, String message) {
        try {
            action.run();
        } catch (ValidationException e) {
            return;
        }
        throw new AssertionError(message + " (исключение не было брошено)");
    }
}