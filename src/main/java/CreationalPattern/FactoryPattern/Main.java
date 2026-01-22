package main.java.CreationalPattern.FactoryPattern;

public class Main {
    public static void main(String[] args) {
        ShapeFactory shapeFactory = new ShapeFactory();
        Shape shape = shapeFactory.getShape("Rectangle");
        shape.computeArea();
        shape.draw();
        Shape shape1 = shapeFactory.getShape("Circle");
        shape1.computeArea();
        shape1.draw();
    }
}
