package main.java.StructuralPattern.DecoratorPattern.BaseClass;

public class VegPizza implements BasePizza{
    @Override
    public String getDescription() {
        return "VegPizza";
    }
    @Override
    public double getCost() {
        return 180.00;
    }
}
