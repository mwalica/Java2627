package models;

public class Student extends Person{

    private int level;

    public Student(int level, String name) {
        super(name);
        this.level = level;
    }

    @Override
    public void presentation() {
        super.presentation();
        IO.println("Jestem studentem " + level + " roku");
    }

    public String goToSchool(String schoolName) {
        return name + " idzie do " + schoolName;
    }
}
