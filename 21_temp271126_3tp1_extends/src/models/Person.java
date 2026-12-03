package models;

public class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void presentation() {
        IO.println("Nazywam się " + name);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
