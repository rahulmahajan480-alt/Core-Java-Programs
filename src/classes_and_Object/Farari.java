package classes_and_Object;
// create a default class
class Car{
    // create car class attributes
    String carName;
    String ownerName;
    int regNumber;

    // Create a class constructor and constructor has same name as class
    public Car(String carName, String ownerName, int regNumber){
        this.carName = carName;
        this.ownerName = ownerName;
        this.regNumber = regNumber;
    }

    // creating car class public method which is called behaviour of class
    public void startEngine(){
        System.out.println("Engine is started");
    }
    public void accelerate(){
        System.out.println("Engine is accelerating");
    }
    public void stopEngine(){
        System.out.println("Engine is stopped");
    }

    // show car information
    public void carInformation(){
        System.out.println("car is owned by : " + this.ownerName);
        System.out.println("regNumber is : " + this.regNumber);
        System.out.println("carName is : " + this.carName);
    }
}
// main class
public class Farari {
    static void main(String[] args) {
        // creating car class object
        Car car = new Car("formula","Rahul", 123456789);
        car.carInformation();
        System.out.println("-----Take a test drive----");
        car.startEngine();
        car.accelerate();
        car.stopEngine();

    }
}
