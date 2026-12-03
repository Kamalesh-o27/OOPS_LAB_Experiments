package LabExp;
import java.util.Scanner;

class Shape {
    public void display() {
        System.out.println("  Area Calculation");
    }
}

class Circle extends Shape {
    public void area(double radius) {
        if (radius <= 0) {
            System.out.println("  Area of Circle = 0");
        } else {
            double result = Math.round(3.14 * radius * radius * 100.0) / 100.0;
            System.out.println("  Area of Circle = " + result);
        }
    }
}

class Rectangle extends Shape {
    public void area(double length, double width) {
        if (length <= 0 || width <= 0) {
            System.out.println("  Area of Rectangle = 0");
        } else {
            double result = length * width;
            if (result == (long) result) {
                System.out.println("  Area of Rectangle = " + (long) result);
            } else {
                System.out.println("  Area of Rectangle = " + result);
            }
        }
    }
}

public class ShapeInheritance_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\n  Enter Radius: ");
        double radius = sc.nextDouble();
        System.out.print("  Enter Length: ");
        double length = sc.nextDouble();
        System.out.print("  Enter Width: ");
        double width = sc.nextDouble();

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.display();
        c.area(radius);
        r.area(length, width);
        System.out.println("  +==================================+");
        System.out.printf("  | %-32s |\n", " Name: Kamalesh S");
        System.out.printf("  | %-32s |\n", " Reg no: 2117250020182");
        System.out.println("  +==================================+");
        sc.close();
    }
}

