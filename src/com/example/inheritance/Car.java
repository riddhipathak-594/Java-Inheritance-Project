package com.example.inheritance;

import com.example.inheritance.capabilities.GPSCapability;

public class Car extends Vehicle implements GPSCapability {

    private final String model;

    private boolean gpsEnabled;

    public Car(String brand, String model, double mileage) {

        super(brand, mileage);

        this.model = model;

        System.out.println("Car() constructor.");
    }

    @Override
    public void start() {

        System.out.println(super.getBrand() + " : "
                + this.getModel() + " has started.");
    }

    public String getModel() {

        return model;
    }

    @Override
    public void switchOnGps() {

        this.gpsEnabled = true;

        System.out.println("GPS is enabled.");
    }

    @Override
    public void switchOffGps() {

        this.gpsEnabled = false;

        System.out.println("GPS is disabled.");
    }

    @Override
    public boolean isGpsEnabled() {

        return this.gpsEnabled;
    }

    @Override
    public void setDestination(float lat, float lon) {

        if (isGpsEnabled()) {

            System.out.println("Setting destination.");

        } else {

            System.out.println(
                    "GPS is turned off, cannot set destination."
            );
        }
    }

    @Override
    public double calculateTravelCost(double distance, double fuelPrice) {

        double baseCost = super.calculateTravelCost(distance, fuelPrice);

        return baseCost * 1.05;
    }
    @Override
    public void displayInfo() {

        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Mileage: " + getMileage() + " km/l");
    }
}