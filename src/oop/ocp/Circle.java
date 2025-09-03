package oop.ocp;

public class Circle extends Shape{

    //init setup

    private double radius;

    //constructor

    public Circle (double radius) {
        setRadius(radius);
    }

    //setter

    public void setRadius(double radius) {
        //valid
        this.radius = radius;
    }


    //inherit

    @Override
    public double calculateArea() {
        return Math.PI*radius*radius;
    }
}
