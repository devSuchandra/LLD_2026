package main.java.CreationalPattern.FactoryMethodPattern;

public class RectangleFactory implements ShapeFactory{
    @Override
    public Shape createShape() {
        return new Rectangle();
    }
}
