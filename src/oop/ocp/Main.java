//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package oop.ocp;

public class Main {
    public static void main(String[] args) {

        /*************************
         Creating different shapes
         *************************/

        System.out.println("\n--------- Creating different shapes ----------\n");

        //test Rectangle
        Rectangle rectangle1 = new Rectangle(2,3);
        System.out.println("rec1.cal(): " + rectangle1.calculateArea());

        //test Circle
        Circle circle1 = new Circle(7);
        System.out.println("cir.cal(): " + circle1.calculateArea());

        //test Ellipse
        Ellipse ellipse1 = new Ellipse(7,1);
        System.out.println("ell1.cal(): " + ellipse1.calculateArea());


        /************************************************
         Calculating their areas using the AreaCalculator
         *************************************************/

        System.out.println("\n--------- using AreaCalculator ----------\n");

        //test AreaCalculator
        AreaCalculator areaCalculator1 = new AreaCalculator();
        System.out.println(".cal(rec1): "+ areaCalculator1.calculateArea(rectangle1) + "\n"
                            + ".cal(cir1): "+ areaCalculator1.calculateArea(circle1) + "\n"
                            + ".cal(ell1): "+ areaCalculator1.calculateArea(ellipse1) + "\n");


        /*******************************************************************
         How adding a new shape doesn't require modifying the AreaCalculator
         *******************************************************************/

        System.out.println("\n--------- adding a new shape ----------\n");

        //Creating different shapes

        Shape triangle1 = new Shape() {

            //setup
            private double base = 4;
            private double height = 6;

            //inherit
            @Override
            public double calculateArea() {
                return 0.5*base*height;
            }

        };

        //Calculating their areas using the AreaCalculator

        System.out.println(".cal(tri1): " + areaCalculator1.calculateArea(triangle1));

    }
}