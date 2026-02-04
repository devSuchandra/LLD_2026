package main.java.CreationalPattern.FactoryMethodPattern.ShipmentLogisticExample;

public class SeaLogistics implements Logistic{
    @Override
    public Transport createTransport() {
        return new Ship();
    }
}
