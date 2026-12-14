package validation;

import model.Bus;

public interface Validator {
    boolean isValidNumber(String number);
    boolean isValidModel(String model);
    boolean isValidMileage(int mileage);
    void validateBus(Bus bus) throws ValidationException;
}
