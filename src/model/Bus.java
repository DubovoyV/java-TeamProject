package model;

import validation.BusValidator;
import validation.Validator;

import java.util.Objects;

public class Bus {
    private final String number;
    private final String model;
    private final int mileage;

    private Bus(Builder builder){
        this.number = builder.number;
        this.model = builder.model;
        this.mileage = builder.mileage;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getNumber() {
        return number;
    }

    public String getModel() {
        return model;
    }

    public int getMileage() {
        return mileage;
    }

    @Override
    public String toString() {
        return String.format("Bus{number='%s', model='%s', mileage=%d}", number, model, mileage);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bus bus = (Bus) o;
        return mileage == bus.mileage && Objects.equals(number, bus.number) && Objects.equals(model, bus.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, model, mileage);
    }

    public static class Builder{
        private static final Validator busValidator = new BusValidator();
        private String number;
        private String model;
        private int mileage;

        public Builder number(String number){
            this.number = number;
            return this;
        }

        public Builder model(String model){
            this.model = model;
            return this;
        }

        public Builder mileage(int mileage){
            this.mileage = mileage;
            return this;
        }

        public Bus build() {
            Bus bus = new Bus(this);
            busValidator.validateBus(bus);
            return bus;
        }
    }

}
