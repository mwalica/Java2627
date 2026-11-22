package model;

import java.util.Random;

public class Person {

    private String name = "Jan";
    private int age = 23;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Person(String name) {
        this.name = name;
        this.age = new Random().nextInt(81) + 18;
    }

    public String presentation() {
        return "Jestem " + name + " i mam " + age + " lat.";
    }

    public void presentation(boolean active) {
        IO.println("Jestem " + name + " i mam " + age + " lat.\nJestem " + (active ? "zatrudniony" : "bezrobotny") + ".");
    }

    public void presentation(double height) {
        IO.println("Jestem " + name + " i mam " + age + " lat.\nMam " + height + "m wzrostu" );
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
