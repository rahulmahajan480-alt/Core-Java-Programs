package Inheritance.casting;
// create a parent class
class Animal1 {
    void  eat() {
        System.out.println("Animal is eating");
    }
}

// child class dog inherit parent class Animals
class Dog1 extends Animal1 {
    void bark() {
        System.out.println("dog is barking");
    }
}

// main class
public class DownCasting {
    static void main(String[] args) {
        Animal1 animal1 = new Dog1();

        //downcasting
        Dog1 dog1 = (Dog1) animal1;

        dog1.eat();
        dog1.bark();

    }
}
