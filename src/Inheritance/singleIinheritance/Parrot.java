package Inheritance.singleIinheritance;
/*
    # It is a Single Inheritance Example.
    # We create a Parent class Bird and Child Class Parrot.
    # create only Child class object because it inherits parent class.

 */

// Parent class Bird
class Bird{
    // instance Method fly
    void fly(){
        System.out.println("I'm flying");
    }
}
public class Parrot extends Bird{
    // instance method

    void color(){
        System.out.println("I'm Black");
    }
    static void main(String[] args) {

        // create  subclass/ Derived class or child class object
        Parrot p = new Parrot();
        p.fly();
        p.color();

    }
}
