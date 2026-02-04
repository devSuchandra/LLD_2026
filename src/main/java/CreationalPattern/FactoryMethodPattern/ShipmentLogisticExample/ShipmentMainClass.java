package main.java.CreationalPattern.FactoryMethodPattern.ShipmentLogisticExample;

public class ShipmentMainClass {
    public static void main(String[] args) {
        //LogisticImplementation logisticImplementation = new LogisticImplementation();
        Logistic logistic = new RoadLogistics();
        Transport  trucktransport = logistic.createTransport();
        trucktransport.delivery();
        Logistic logistic2 = new SeaLogistics();
        Transport  shipTransport = logistic2.createTransport();
        shipTransport.delivery();
    }
}
