package model;


import java.util.Random;

public class Person{

    private String name = "Jan";
    private int age = 23;
    private boolean isAdult = true;

    public Person() {};

    public Person(String name, int age, boolean isAdult) {
        this.name = name;
        this.age = age;
        this.isAdult = isAdult;
        IO.println("Obiekt został utworzony");
    }

    public Person(String name) {
        this.name = name;
        this.age = new Random().nextInt(100) + 1;
        this.isAdult = age > 17;
    }

    public void presentation() {
        IO.println("Jestem " + name + " i mam " + age + " lat\nJestem " + (isAdult ? " dorosły" : "dzieckiem"));
    }

    //getter

    public String getName() {
        return name.toUpperCase();
    }

    public int getAge() {
        return age;
    }

//    public boolean isAdult() {
//        return isAdult;
//    }

    //settery
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if(age >= 0) {
            this.age = age;
            this.isAdult = age > 17;
        } else {
            IO.println("Wiek powinin być większy od zera");
        }

    }

    @Override
    public String toString() {
        return "Name: " + name + "\nage: " + age + "\n-------";
    }
}