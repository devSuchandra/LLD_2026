package main.java.StructuralPattern.DecoratorPattern.Decorators;

import main.java.StructuralPattern.DecoratorPattern.BaseClass.BasePizza;

public class BBQChicken extends ToppingDecorator{
    public BBQChicken(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + "BBQ Chicken";
    }

    @Override
    public double getCost() {
        return basePizza.getCost() + 100;
    }
}
