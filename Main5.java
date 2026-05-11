import java.util.Scanner;

class Shape {
    void calculateArea() {
        System.out.println("Calculate Area");
    }
}
    
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area = " + area);
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    void calculateArea() {
        double area = length * width;
        System.out.println("Rectangle Area = " + area);
    }
}

public class Main5 {
    public static void main(String[] args) {S
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Circle Radius = ");
        double r = sc.nextDouble();
        Circle c = new Circle(r);

        System.out.print("Enter Rectangle Length = ");
        double l = sc.nextDouble();

        System.out.print("Enter Rectangle Width = ");
        double w = sc.nextDouble();
        Rectangle rec = new Rectangle(l, w);

        System.out.println();
        c.calculateArea();

        System.out.println();
        rec.calculateArea();

        sc.close();
    }
}
