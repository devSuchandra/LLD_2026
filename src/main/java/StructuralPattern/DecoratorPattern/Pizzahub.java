package main.java.StructuralPattern.DecoratorPattern;

import main.java.StructuralPattern.DecoratorPattern.BaseClass.BasePizza;
import main.java.StructuralPattern.DecoratorPattern.BaseClass.NonVegPizza;
import main.java.StructuralPattern.DecoratorPattern.BaseClass.PlainMargaritaPizza;
import main.java.StructuralPattern.DecoratorPattern.Decorators.*;

public class Pizzahub {
    public static void main(String[] args) {
//        BasePizza nonVegPizza = new NonVegPizza();
//        //BasePizza basePizza2 = new ExtraVeggies(basePizza1);
//        ToppingDecorator ExtraCheeseNonvegPizza = new ExtraCheese(nonVegPizza);
//        ToppingDecorator ExtraCheeseNonvegPizzaWithBBQChicken = new BBQChicken(ExtraCheeseNonvegPizza);
//
//        System.out.println(ExtraCheeseNonvegPizzaWithBBQChicken.getCost());
//        System.out.println(ExtraCheeseNonvegPizzaWithBBQChicken.getDescription());
//        ------------------------------------------------------------------------------
        BasePizza cheeseMargaritaPizza = new ExtraCheese(new PlainMargaritaPizza());
        System.out.println(cheeseMargaritaPizza.getCost());
        System.out.println(cheeseMargaritaPizza.getDescription());

        BasePizza cheesePaneerMargaritaPizza = new Paneer(cheeseMargaritaPizza);
        System.out.println(cheesePaneerMargaritaPizza.getDescription());
        System.out.println(cheesePaneerMargaritaPizza.getCost());

    }
}
