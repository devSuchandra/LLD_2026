package main.java.BehavioralPatterns.Strategy_Pattern.Vehicle;

import main.java.BehavioralPatterns.Strategy_Pattern.Strategy.DrivingStrategy;

public class EVVehicle extends Vehicle{
    public EVVehicle(DrivingStrategy drivingStrategy) {
        super(drivingStrategy);
    }
}
