package models;

public class Student extends Person {
    private int level;

    public Student(String name, int age, int level) {
        super(name, age);
        this.level = level;
    }

    public Student(String name) {
        super(name, 21);
        this.level = 1;
    }

    @Override
    public void presentation() {
        super.presentation();
        IO.println( name + " jest na poziomie " + level);
    }

    public int getLevel() {
        return level;
    }
}
