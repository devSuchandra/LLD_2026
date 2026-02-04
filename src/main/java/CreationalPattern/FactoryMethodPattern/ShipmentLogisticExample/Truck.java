package main.java.CreationalPattern.FactoryMethodPattern.ShipmentLogisticExample;

public class Truck implements Transport{
    @Override
    public void delivery() {
        System.out.println("Delivering by land in a box trailer.");
    }
}
