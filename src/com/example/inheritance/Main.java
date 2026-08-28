package com.example.inheritance;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        double distance = 300;
        double fuelPrice = 100;

        // =====================================================
        // Vehicle
        // =====================================================

        Vehicle vehicle = new Vehicle("Tata", 20);

        System.out.println("===== Vehicle Travel Cost =====");

        System.out.println(vehicle.getBrand() + " Ace");

        System.out.println(
                "Mileage: " + vehicle.getMileage() + " km/l"
        );

        System.out.printf(
                "Travel Cost: ₹%.2f%n",
                vehicle.calculateTravelCost(distance, fuelPrice)
        );

        // =====================================================
        // Car
        // =====================================================

        Car car = new Car("Honda", "City", 18);

        System.out.println();
        System.out.println("===== Car Travel Cost =====");

        System.out.println(
                car.getBrand() + " " + car.getModel()
        );

        System.out.println(
                "Mileage: " + car.getMileage() + " km/l"
        );

        System.out.printf(
                "Travel Cost: ₹%.2f%n",
                car.calculateTravelCost(distance, fuelPrice)
        );

        // =====================================================
        // SUV
        // =====================================================

        Suv suv = new Suv(
                "Toyota",
                "Fortuner",
                12,
                true
        );

        System.out.println();
        System.out.println("===== SUV Travel Cost =====");

        System.out.println(
                suv.getBrand() + " " + suv.getModel()
        );

        System.out.println(
                "Mileage: " + suv.getMileage() + " km/l"
        );

        System.out.printf(
                "Travel Cost: ₹%.2f%n",
                suv.calculateTravelCost(distance, fuelPrice)
        );

        // =====================================================
        // Upcasting and Runtime Polymorphism
        // =====================================================

        System.out.println();
        System.out.println("===== Runtime Polymorphism =====");

        Vehicle vehicleReference = suv;

        System.out.println("Reference Type : Vehicle");

        System.out.println(
                "Actual Type    : "
                        + vehicleReference.getClass().getSimpleName()
        );

        System.out.println(
                "Calculation    : Suv.calculateTravelCost()"
        );

        System.out.printf(
                "Travel Cost    : ₹%.2f%n",
                vehicleReference.calculateTravelCost(
                        distance,
                        fuelPrice
                )
        );

        // =====================================================
        // List<Vehicle>
        // =====================================================

        System.out.println();
        System.out.println("===== Vehicle Collection =====");

        List<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(vehicle);
        vehicles.add(car);
        vehicles.add(suv);

        vehicles.add(
                new Car("Honda", "Amaze", 18)
        );

        vehicles.add(
                new Suv(
                        "Mahindra",
                        "XUV700",
                        12,
                        true
                )
        );

        for (Vehicle v : vehicles) {

            System.out.println();

            System.out.println(
                    v.getBrand()
                            + " - "
                            + v.getClass().getSimpleName()
            );

            System.out.println(
                    "Mileage: "
                            + v.getMileage()
                            + " km/l"
            );

            System.out.printf(
                    "Travel Cost: ₹%.2f%n",
                    v.calculateTravelCost(
                            distance,
                            fuelPrice
                    )
            );
        }
    }
}