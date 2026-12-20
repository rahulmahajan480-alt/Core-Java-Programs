package Inheritance.casting;

// parent class
class Animals {
    void eat(){
        System.out.println(" Animal is eating eating");
    }
}
// Child class
class Dogs extends Animals{
    @Override
    void eat(){
        System.out.println("Dog is eating");
    }
}
// child class
class  Cats extends Animals{
    @Override
    void eat(){
        System.out.println("Cat is eating");
    }
}
// cow class
class Cows extends Animals{
    @Override
    void eat(){
        System.out.println("Cow is eating");
    }
}
public class Upcasting1 {
    static void main(String[] args) {

        // now creating Animal class reference
        Animals animal;
        animal = new Dogs();    // upcasting
        animal.eat();

        // again upcasting
        animal = new Cats();
        animal.eat();

        // again upcasting
        animal = new Cows();
        animal.eat();

    }
}
