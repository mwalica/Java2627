package models;

public class Rectangle extends Shape {
    private int a;
    private int b;

    public Rectangle(int a, int b) {
        super("prostkąt");
        this.a = a;
        this.b = b;
    }

    public Rectangle(int a) {
        super("kwadrat");
        this.a = a;
        this.b = a;
    }

    @Override
    public double area() {
        return a*b;
    }

    @Override
    public double perimeter() {
        return 2*a+2*b;
    }
}
