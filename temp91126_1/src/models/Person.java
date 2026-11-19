package models;

import java.util.concurrent.ThreadLocalRandom;

public class Person {
    protected String name;
    protected int age;

    public Person(String name) {
        this.name = name;
        this.age = ThreadLocalRandom.current().nextInt(18,32);
    }


    public void presentation() {
        IO.println("Jestem " + name + " i mam " + age + " lat");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
