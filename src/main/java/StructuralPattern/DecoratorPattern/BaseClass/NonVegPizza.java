package main.java.StructuralPattern.DecoratorPattern.BaseClass;

public class NonVegPizza implements BasePizza{
    @Override
    public String getDescription() {
        return "Nonveg Pizza";
    }

    @Override
    public double getCost() {
        return 250.00;
    }
}
