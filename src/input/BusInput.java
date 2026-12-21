package input;

import model.Bus;
import validation.ValidationException;

import java.util.Scanner;

public class BusInput {
    public Bus readBus(
            Scanner scanner) {
        while (true) {
            System.out.print("Введите номер (например, А123ВС77): ");
            String number = scanner.nextLine().trim();
            System.out.print("Введите модель: ");
            String model = scanner.nextLine().trim();
            System.out.print("Введите пробег: ");
            String mileageStr = scanner.nextLine().trim();
            try {
                int mileage = Integer.parseInt(mileageStr);
                return Bus.builder()
                        .number(number)
                        .model(model)
                        .mileage(mileage)
                        .build();
            } catch (NumberFormatException e) {
                System.out.println("Пробег должен быть числом. Попробуйте снова.");
            } catch (ValidationException e) {
                System.out.println("Ошибка валидации: " + e.getMessage() + ". Попробуйте снова.");
            }
        }
    }

    public collection.CustomList<Bus> readMany(Scanner scanner, int count) {
        collection.CustomList<Bus> result = new collection.ArrayCustomList<>();
        for (int i = 1; i <= count; i++) {
            System.out.println("--- Автобус #" + i + " из " + count + " ---");
            result.add(readBus(scanner));
        }
        return result;
    }
}
