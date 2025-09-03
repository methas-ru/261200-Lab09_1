package oop.ocp;

public class Ellipse extends Shape{

    //init setup

    private double major;
    private double minor;

    //constructor

    public Ellipse (double major, double minor){
        setMajor(major);
        setMinor(minor);
    }

    //setter

    public void setMajor(double major) {
        //valid
        this.major = major;
    }

    public void setMinor(double minor) {
        //valid
        this.minor = minor;
    }

    //inherit

    @Override
    public double calculateArea() {
        return Math.PI*major*minor;
    }
}
