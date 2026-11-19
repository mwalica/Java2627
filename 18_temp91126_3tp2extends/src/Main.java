import models.Person;
import models.Student;

void main() {
    Person person1 = new Person("Karol", 56);
    Student student1 = new Student(2, "Gustaw");
    Person student2 = new Student(1);

    person1.presentation();
    student1.presentation();
    student2.presentation();

    student1.goToSchool("UŚ");
    student2.presentation();
}