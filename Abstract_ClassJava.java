import java.util.*;

abstract class Shape {
    int a, b;

    abstract void printArea();
}

class Rectangle extends Shape {
    void printArea() {
        System.out.println("Rectangle Area: " + (a * b));
    }
}

class Triangle extends Shape {
    void printArea() {
        System.out.println("Triangle Area: " + (0.5 * a * b));
    }
}

class Circle extends Shape {
    void printArea() {
        System.out.println("Circle Area: " + (3.14 * a * a));
    }
}

public class Abstract_ClassJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Rectangle r = new Rectangle();
        r.a = sc.nextInt();
        r.b = sc.nextInt();

        Triangle t = new Triangle();
        t.a = sc.nextInt();
        t.b = sc.nextInt();

        Circle c = new Circle();
        c.a = sc.nextInt();

        r.printArea();
        t.printArea();
        c.printArea();
    }
}