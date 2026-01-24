package main.java.StructuralPattern.DecoratorPattern.Decorators;

import main.java.StructuralPattern.DecoratorPattern.BaseClass.BasePizza;

public class ExtraCheese extends ToppingDecorator {
    public ExtraCheese(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + "Extra cheese";
    }

    @Override
    public double getCost() {
        return basePizza.getCost() + 30;
    }
}
