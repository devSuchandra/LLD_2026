package main.java.CreationalPattern.FactoryMethodPattern.ShipmentLogisticExample;

public class Ship implements Transport{
    @Override
    public void delivery() {
        System.out.println("Delivering by sea in a container ship.");
    }
}
