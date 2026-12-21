package Inheritance_Super.Super;
/*
       # This Program Demonstrates Calling Constructor in Inheritance.
       # How Parent class constructor Executes Automatically When we create and
         Object of the child class.
 */

// create parent class
class Test{
    Test(){
        System.out.println("Parent class Constructor");
    }
}
// child class
public class InheritanceWithConstructor extends Test{
    // create a child class constructor
    InheritanceWithConstructor(){
        // here java automatically Insert super() as the first statement when no explicit constructor invocation is provided.
        System.out.println("Child class Constructor");
    }
    void xyz(){
        System.out.println("Child class Method");
    }
    static void main(String[] args) {

        // create a child class object
        InheritanceWithConstructor obj = new InheritanceWithConstructor();
        obj.xyz();
    }
}
