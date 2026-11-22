import model.Car;
import model.Const;
import model.Person;

void main() {
//    Person person1 = new Person("Adam");
//
//    person1.presentation(true);
//    person1.presentation(1.74);
//    IO.println(person1.presentation());

    Car car1 = new Car("Fiat", 2021);
    Car car2 = new Car("Opel", 2019);
    Car car3 = new Car("Toyota", 2019);
//
//    car3.showCar();

    IO.println(Const.PROGRAM_NAME);
    IO.println(Const.VERSION);
    IO.println(Car.numberOfCars);
}