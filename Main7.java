class Calculator {

    public int add(int a, int b) {
        return a + b;
    }
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    public double add(double a, double b) {
        return a + b;
    }
    public double add(int a, double b) {
        return a + b;
    }
    public int multiply(int a, int b) {
        return a * b;
    }
    public int multiply(int a, int b, int c) {
        return a * b * c;
    }
    public double multiply(double a, double b) {
        return a * b;
    }
    public double multiply(int a, double b) {
        return a * b;
    }
}

public class Main7 {

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("--- Addition Operations ---");
        System.out.println("Add two integers: " + calc.add(10, 20));
        System.out.println("Add three integers: " + calc.add(10, 20, 30));
        System.out.println("Add two doubles: " + calc.add(10.5, 20.5));
        System.out.println("Add different data types: " + calc.add(10, 20.5));

        System.out.println("\n--- Multiplication Operations ---");
        System.out.println("Multiply two integers: " + calc.multiply(5, 4));
        System.out.println("Multiply three integers: " + calc.multiply(2, 3, 4));
        System.out.println("Multiply two doubles: " + calc.multiply(2.5, 4.0));
        System.out.println("Multiply different data types: " + calc.multiply(5, 2.5));
    }
}

