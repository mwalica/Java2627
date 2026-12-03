import models.Person;
import models.Student;

void main() {
    Student student = new Student("Jan", 23, 3);
    Person person = new Person("Adam", 19);

    student.presentation();
    person.presentation();

}