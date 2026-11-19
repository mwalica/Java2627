import model.Person;

void main() {
    Person person1 = new Person();
    Person person2 = new Person("Adam", 45, true);
    Person person3 = new Person("Anna");

    person2.setAge(11);
    person2.presentation();
    IO.println(person2.getName());

    IO.println(person1);
    IO.println(person2.toString());
}