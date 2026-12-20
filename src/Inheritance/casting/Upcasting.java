package Inheritance.casting;

// parent class
class Animal{
    void eat(){
        System.out.println("I am eating");
    }
}
// Child Class
class Dog extends Animals {
    void bark(){
        System.out.println("I am barking");
    }
}
public class Upcasting {
    static void main(String[] args) {
        // create reference and object of child class
        Dog d = new Dog();
        // upcasting
        Animals a = d;
        a.eat();
    }
}
