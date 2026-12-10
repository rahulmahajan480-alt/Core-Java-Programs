package classes_and_Object;
// default class
class demo{
    String name = "Java";

}
// public class
// Mian method always declare within public class
public class ClassDemo {
    static void main(String[] args) {
        System.out.println("Hello World");
        demo demo = new demo();
        System.out.println(demo.name);
    }
}
