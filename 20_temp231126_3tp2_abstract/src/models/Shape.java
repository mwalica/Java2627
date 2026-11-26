package models;

public abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    public void presentation() {
        IO.println("Jestem " + name);
    }

    public abstract double area();

    public abstract double perimeter();


    public String getName() {
        return name;
    }
}
