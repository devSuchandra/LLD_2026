package main.java.CreationalPattern.FactoryMethodPattern;

public class CircleFactory implements ShapeFactory{
    @Override
    public Shape createShape() {
        return new Circle();
    }
}
