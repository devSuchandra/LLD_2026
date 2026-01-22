package main.java.BehavioralPatterns.Strategy_Pattern.Strategy;

public class EVDriveStrategy implements DrivingStrategy{
    @Override
    public void drive() {
        System.out.println("EV Vehicle will have EV Driving strategy");
    }
}
