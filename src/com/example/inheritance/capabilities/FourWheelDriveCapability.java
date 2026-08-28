package com.example.inheritance.capabilities;

/**
 * Interfaces
 * - are public and abstract by default
 * - are used to define methods that can be implemented onto any class
 * - we use implements keyword to inherit an interface
 * - multiple interfaces can be applied on a same class
 */
public interface FourWheelDriveCapability {

    boolean isFourWheelDrivePresent();

    void activateFourWheelDrive();

    void deActivateFourWheelDrive();

    void checkOffRoadReadiness();
}
