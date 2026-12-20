package validation;

import model.Bus;

import java.util.regex.Pattern;

public class BusValidator implements Validator{
    private static final int MODEL_MIN_LENGTH = 1;
    private static final int MODEL_MAX_LENGTH = 50;
    private static final int MILEAGE_MAX = 10000000;
    private static final Pattern NUMBER_PATTERN =
            Pattern.compile("^[АВЕКМНОРСТУХ]\\d{3}[АВЕКМНОРСТУХ]{2}\\d{2,3}$");

    @Override
    public boolean isValidNumber(String number) {
        return number != null && NUMBER_PATTERN.matcher(number).matches();
    }

    @Override
    public boolean isValidModel(String model) {
        return model != null && model.trim().length() >= MODEL_MIN_LENGTH && model.length() <= MODEL_MAX_LENGTH;
    }

    @Override
    public boolean isValidMileage(int mileage) {
        return mileage >= 0 && mileage <= MILEAGE_MAX;
    }

    @Override
    public void validateBus(Bus bus) {
        if (!isValidNumber(bus.getNumber())) {
            throw new ValidationException(
                    "Невалидный номер автобуса: '" + bus.getNumber() + "' (ожидается формат А123ВС26)");
        }
        if (!isValidModel(bus.getModel())) {
            throw new ValidationException(
                    "Невалидная модель: '" + bus.getModel() + "' (длина 1–50, не пустая)");
        }
        if (!isValidMileage(bus.getMileage())) {
            throw new ValidationException(
                    "Невалидный пробег: " + bus.getMileage() + " (допустимо 0–10'000'000)");
        }
    }
}