package main.java.BehavioralPatterns.Strategy_Pattern.Strategy;

public class SportsDrivingStrategy implements DrivingStrategy{
    @Override
    public void drive() {
        System.out.println("Sports Vehicle will have Sprots Driving strategy");
    }
}
