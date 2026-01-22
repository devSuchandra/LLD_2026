package main.java.BehavioralPatterns.Strategy_Pattern.Vehicle;

import main.java.BehavioralPatterns.Strategy_Pattern.Strategy.DrivingStrategy;

public class SportsVehicle extends Vehicle{
    public SportsVehicle(DrivingStrategy drivingStrategy) {
        super(drivingStrategy);
    }
}
