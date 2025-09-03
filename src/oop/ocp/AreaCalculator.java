package oop.ocp;

/*OCP encourage user to implement the extension
without modifying this class (File: AreaCalculator.java). */

public class AreaCalculator {
    public double calculateArea(Shape shape) {
        return shape.calculateArea();
    }
}
