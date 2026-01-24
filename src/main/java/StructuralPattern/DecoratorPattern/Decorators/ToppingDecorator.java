package main.java.StructuralPattern.DecoratorPattern.Decorators;

import main.java.StructuralPattern.DecoratorPattern.BaseClass.BasePizza;

public abstract class ToppingDecorator implements BasePizza {
    BasePizza basePizza;
    public ToppingDecorator(BasePizza basePizza){
        this.basePizza = basePizza;
    }
}
