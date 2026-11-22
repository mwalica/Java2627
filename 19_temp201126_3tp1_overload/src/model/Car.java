package model;

public class Car {

    //pola obiektu
    public String name;
    public int productionYear;

    //pole właściwość class
    public static int numberOfCars = 0;

    public Car(String name, int productionYear) {
        this.name = name;
        this.productionYear = productionYear;
        numberOfCars++;
    }

    public void showCar() {
        IO.println("Samochód " + name + " istnieje");
        IO.println("Liczba wszytskich samochodów: " + numberOfCars);
    }

    public static void info(Car car) {
        //Car car = new Car("Mazda", 2011);
        IO.println("Samochód " + car.name + " istnieje");
        IO.println("Liczba wszytskich samochodów(static): " + numberOfCars);
    }
}
