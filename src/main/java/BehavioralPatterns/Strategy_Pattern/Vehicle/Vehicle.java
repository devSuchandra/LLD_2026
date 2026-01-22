package main.java.BehavioralPatterns.Strategy_Pattern.Vehicle;

import main.java.BehavioralPatterns.Strategy_Pattern.Strategy.DrivingStrategy;

public class Vehicle {
    DrivingStrategy drivingStrategy;
    public Vehicle(DrivingStrategy drivingStrategy){
        this.drivingStrategy = drivingStrategy;
    }
    public void vehicleDriving(){
        System.out.println("Class name: " + this.getClass().getName() );
        drivingStrategy.drive();
    }
}
