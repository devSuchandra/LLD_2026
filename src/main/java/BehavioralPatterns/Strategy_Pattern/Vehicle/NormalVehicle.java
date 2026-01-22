package main.java.BehavioralPatterns.Strategy_Pattern.Vehicle;

import main.java.BehavioralPatterns.Strategy_Pattern.Strategy.DrivingStrategy;

public class NormalVehicle extends Vehicle{
    public NormalVehicle(DrivingStrategy drivingStrategy) {
        super(drivingStrategy);
    }
}
