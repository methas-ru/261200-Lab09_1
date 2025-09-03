package oop.ocp;

public class Rectangle extends Shape{

    /**********************************************
    ***************** init setup ******************
     **********************************************/

    private double width;
    private double height;

    /**********************************************
     ***************** constructor ******************
     **********************************************/

    public Rectangle(double width, double height) {
        setWidth(width);
        setHeight(height);
    }

    /**********************************************
     ***************** setter ******************
     **********************************************/

    public void setWidth(double width) {
        //valid
        this.width = width;
    }

    public void setHeight(double height) {
        //valid
        this.height = height;
    }

    /**********************************************
     ***************** inherit ******************
     **********************************************/

    @Override
    public double calculateArea() {
        return width*height;
    }
}
