package main.java.BehavioralPatterns.Strategy_Pattern;

import main.java.BehavioralPatterns.Strategy_Pattern.Strategy.DrivingStrategy;
import main.java.BehavioralPatterns.Strategy_Pattern.Strategy.EVDriveStrategy;
import main.java.BehavioralPatterns.Strategy_Pattern.Strategy.NormalDriveStrategy;
//import main.java.BehavioralPatterns.Strategy_Pattern.Vehicle.NormalVehicle;
import main.java.BehavioralPatterns.Strategy_Pattern.Strategy.SportsDrivingStrategy;
import main.java.BehavioralPatterns.Strategy_Pattern.Vehicle.EVVehicle;
import main.java.BehavioralPatterns.Strategy_Pattern.Vehicle.NormalVehicle;
import main.java.BehavioralPatterns.Strategy_Pattern.Vehicle.SportsVehicle;
import main.java.BehavioralPatterns.Strategy_Pattern.Vehicle.Vehicle;

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new NormalVehicle(new NormalDriveStrategy());
        vehicle.vehicleDriving();
        Vehicle vehicle1 = new SportsVehicle(new SportsDrivingStrategy());
        vehicle1.vehicleDriving();
        Vehicle vehicle2 = new EVVehicle(new EVDriveStrategy());
        vehicle2.vehicleDriving();
    }
}
