package models;

import java.util.concurrent.ThreadLocalRandom;

public class Student extends Person {

    private int level;

    public Student(int level, String name) {
        super(name, ThreadLocalRandom.current().nextInt(18, 32));
        this.level = level;
    }
    public Student(int level) {
        super("Adam", 24);
        this.level = level;
    }

    @Override
    public void presentation() {
        super.presentation();
        IO.println("Jestem studentem " + level + " roku.");
    }

    public String goToSchool(String schoolName) {
        return name + " idzie do " + schoolName;
    }

}
