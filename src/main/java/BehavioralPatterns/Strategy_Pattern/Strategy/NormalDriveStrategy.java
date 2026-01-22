package main.java.BehavioralPatterns.Strategy_Pattern.Strategy;

public class NormalDriveStrategy implements DrivingStrategy{
    @Override
    public void drive() {
        System.out.println("Normal Vehicle will have Normal Driving strategy");
    }
}
