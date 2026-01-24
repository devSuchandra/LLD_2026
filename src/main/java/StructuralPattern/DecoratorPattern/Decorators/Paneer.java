package main.java.StructuralPattern.DecoratorPattern.Decorators;

import main.java.StructuralPattern.DecoratorPattern.BaseClass.BasePizza;

public class Paneer extends ToppingDecorator{
    public Paneer(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + " Paneer toppings";
    }

    @Override
    public double getCost() {
        return basePizza.getCost() + 70;
    }
}
