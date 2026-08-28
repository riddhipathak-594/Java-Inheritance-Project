package com.example.inheritance;

public class Vehicle {

    protected final String brand;
    protected int speed;

    // Encapsulated mileage
    private final double mileage;

    public Vehicle(String brand, double mileage) {

        this.brand = brand;
        this.mileage = mileage;

        System.out.println("Vehicle(brand, mileage) constructor.");
    }

    public int getSpeed() {
        return speed;
    }

    public String getBrand() {
        return brand;
    }

    public double getMileage() {
        return mileage;
    }

    public void start() {
        System.out.println(brand + " vehicle has started.");
    }

    public void stop() {

        speed = 0;

        System.out.println("Vehicle stopped.");
    }

    public void accelerate() {

        speed += 10;

        System.out.println("Vehicle accelerated.");
    }

    public double calculateTravelCost(double distance, double fuelPrice) {

        return calculateBaseTravelCost(distance, fuelPrice);
    }

    protected double calculateBaseTravelCost(double distance, double fuelPrice) {

        double fuelRequired = distance / mileage;

        return fuelRequired * fuelPrice;
    }
    public void displayInfo() {

        System.out.println("Brand: " + brand);
        System.out.println("Mileage: " + mileage + " km/l");
    }
}