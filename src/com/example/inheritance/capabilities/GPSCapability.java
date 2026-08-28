package com.example.inheritance.capabilities;

public interface GPSCapability {

    void switchOnGps();

    void switchOffGps();

    boolean isGpsEnabled();

    default void setDestination(float lat, float lon){
        if(isCordinatedValid(lat,lon)){
            System.out.println("Destination set");
            return;
        }
        System.err.println("Failed to set destination, invalid cordinatews");
    }

    // private static methods
    private static boolean isCordinatedValid(float lat, float lon) {
        return lat >= -90 && lat <= 90 && lon >= -180 && lon <= 180;
    }

    // GPS Tracking: Must be enabled for Taxi/Corporate buyers only
    // default methods
    // methods with body
    // defined inside an interface
    // not mandatory to override
    default void trackLocation() {
        System.out.println("Tracking live location");
    }

    default void reportLocationtoCentral() {
        System.out.println("Reported location to corporate servers");
    }


}
