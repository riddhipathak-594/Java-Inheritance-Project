package com.example.inheritance;

public class FleetCar extends Car {

    public FleetCar(String brand, String model, double mileage) {

        super(brand, model, mileage);

    }

    @Override
    public void trackLocation() {

        super.trackLocation();

    }

    @Override
    public void reportLocationtoCentral() {

        super.reportLocationtoCentral();

    }

}