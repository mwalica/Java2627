import models.Person;
import models.Student;

void main() {
    Person person1 = new Person("Karolek");
    Student student1 = new Student(2, "Gustaw");
    Person student2 = new Student(3, "Janek");

    person1.presentation();
    student1.presentation();
    student2.presentation();
    IO.println(student1.goToSchool("Politechnika Śląska"));
}