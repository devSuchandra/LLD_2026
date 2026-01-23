package main.java.CreationalPattern.FactoryMethodPattern;

public class Main {
    public static void main(String[] args) {
        ShapeFactoryMethod shapeFactoryMethod = new ShapeFactoryMethod();
        Shape shape = shapeFactoryMethod.getShape(ShapeType.Rectangle);
        shape.draw();
        shape.computeArea();
    }
}
