package main.java.CreationalPattern.FactoryMethodPattern.ShipmentLogisticExample;

public class RoadLogistics implements Logistic{
    @Override
    public Transport createTransport() {
        return new Truck();
    }
}
