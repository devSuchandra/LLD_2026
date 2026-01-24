package main.java.StructuralPattern.DecoratorPattern.Decorators;

import main.java.StructuralPattern.DecoratorPattern.BaseClass.BasePizza;

public class ExtraVeggies extends ToppingDecorator{

    public ExtraVeggies(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + "Extra veggies";
    }

    @Override
    public double getCost() {
        return basePizza.getCost() + 40;
    }
}
