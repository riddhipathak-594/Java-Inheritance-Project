package com.example.inheritance;

import com.example.inheritance.capabilities.FourWheelDriveCapability;

public class Suv extends Car implements FourWheelDriveCapability {

    private final boolean fourWheelDrivePresent;

    private boolean fourWheelDriveActive;

    public Suv(String brand,
               String model,
               double mileage,
               boolean fourWheelDriveActive) {

        super(brand, model, mileage);

        this.fourWheelDrivePresent = fourWheelDriveActive;
        this.fourWheelDriveActive = fourWheelDriveActive;
    }

    @Override
    public boolean isFourWheelDrivePresent() {

        return fourWheelDrivePresent;
    }

    @Override
    public void activateFourWheelDrive() {

        this.fourWheelDriveActive = true;
    }

    @Override
    public void deActivateFourWheelDrive() {

        this.fourWheelDriveActive = false;
    }

    @Override
    public void start() {

        System.out.println(super.getBrand() + " : "
                + this.getModel()
                + " SUV has started with "
                + (this.isFourWheelDrivePresent()
                ? "4WD"
                : "No 4WD"));
    }

    public boolean isFourWheelDriveActive() {

        return fourWheelDriveActive;
    }

    @Override
    public void checkOffRoadReadiness() {

        if (this.isFourWheelDrivePresent()
                && isFourWheelDriveActive()) {

            System.out.println(
                    this.getBrand() + " "
                            + this.getModel()
                            + " SUV ready for off-road."
            );

        } else {

            System.out.println(
                    this.getBrand() + " "
                            + this.getModel()
                            + " SUV is not capable off-road."
            );
        }
    }

    @Override
    public double calculateTravelCost(double distance, double fuelPrice) {

        double baseCost = calculateBaseTravelCost(distance, fuelPrice);

        return baseCost * 1.15;
    }
    
    @Override
    public void displayInfo() {

        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Mileage: " + getMileage() + " km/l");
    }
}