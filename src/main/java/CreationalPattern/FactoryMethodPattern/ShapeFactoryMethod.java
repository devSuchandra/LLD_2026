package main.java.CreationalPattern.FactoryMethodPattern;

public class ShapeFactoryMethod {
    Shape shape;
    public Shape getShape(ShapeType shapeType){

        if(shapeType == ShapeType.Circle){
            ShapeFactory shapeFactory = new CircleFactory();
            shape = shapeFactory.createShape();
        } else if (shapeType == ShapeType.Rectangle) {
            ShapeFactory shapeFactory = new RectangleFactory();
            shape = shapeFactory.createShape();
        } else if (shapeType == ShapeType.Square) {
            ShapeFactory shapeFactory = new SqareFactory();
            shape = shapeFactory.createShape();
        }
        return shape;
    }
}
