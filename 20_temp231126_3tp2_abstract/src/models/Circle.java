package models;

public class Circle extends Shape{
    private int radius;

    public Circle(int radius) {
        super("koło");
        this.radius = radius;
    }

    @Override
    public void presentation() {
        IO.println("Jestem " + name + " o promieniu " + radius);
    }

    @Override
    public double area() {
        return Math.PI*Math.pow(radius, 2);
    }

    @Override
    public double perimeter() {
        return 2*Math.PI*radius;
    }
}
