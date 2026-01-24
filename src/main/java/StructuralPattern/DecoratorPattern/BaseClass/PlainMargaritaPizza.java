package main.java.StructuralPattern.DecoratorPattern.BaseClass;

public class PlainMargaritaPizza implements BasePizza{
    @Override
    public String getDescription() {
        return "Plain Margarita pizza";
    }

    @Override
    public double getCost() {
        return 110.00;
    }
}
