package main.java.CreationalPattern.FactoryMethodPattern;

public class SqareFactory implements ShapeFactory{
    @Override
    public Shape createShape() {
        return new Square();
    }
}
