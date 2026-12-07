class Shape {

    double area() {
        return 0;
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {

    private double length;
    private double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Triangle extends Shape {

    private double base;
    private double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class Main21 {

    public static void main(String[] args) {
        Shape shape;

        shape = new Circle(5);
        System.out.printf("Area of Circle: %.2f%n", shape.area());

        shape = new Rectangle(10, 5);
        System.out.printf("Area of Rectangle: %.2f%n", shape.area());

        shape = new Triangle(8, 6);
        System.out.printf("Area of Triangle: %.2f%n", shape.area());
    }
}

