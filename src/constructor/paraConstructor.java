package constructor;
// when instance and parameter variable same name
public class paraConstructor {
    // instance variable
    int age;
    String name;

    // create constructor
    public paraConstructor(int age, String name) {
        this.age = age;
        this.name  = name;
    }
    static void main(String[] args) {
        //creating class instance/ Object and constructor invoked
        paraConstructor obj = new paraConstructor(11,"Rahul");
        System.out.println(obj.age);
        System.out.println(obj.name);
    }
}
