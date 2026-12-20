package Inheritance.multilevel;
/*
    # In this Program we understand Multilevel Inheritance.
    # In Which a subclass also Inherit by another child class.
 */


// parent class
class Bird{
    // instance method
    void fly(){
        System.out.println("I am flying");
    }
}
// child class Parrot
class Parrot extends Bird{
    void color(){
        System.out.println("I am Red");
    }
}
// child class SingingParrot
class SingingParrot extends Parrot {
    void isSinging(){
        System.out.println("I am Singing");
    }
}
// main class
public class MultilevelInheritance {
    static void main(String[] args) {
        // we create a SingingParrot Object only
        SingingParrot p = new SingingParrot ();
        p.color();
        p.isSinging();
        p.fly();
    }
}
