//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package oop.ocp;

public class Main {
    public static void main(String[] args) {

        //test rectangle
        Rectangle rectangle1 = new Rectangle(2,3);
        System.out.println("rectangle1.calculateArea(): " + rectangle1.calculateArea());

        //test circle
        Circle circle1 = new Circle(7);
        System.out.println("circle1.calculateArea(): " + circle1.calculateArea());

        //test ellipse
        Ellipse ellipse1 = new Ellipse(7,1);
        System.out.println("ellipse1.calculateArea(): " + ellipse1.calculateArea());

    }
}