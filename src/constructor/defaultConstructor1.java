package constructor;

public class defaultConstructor1 {
    //instance variable declaration
    int age;
    String name;

    // creating a method show
    public void show(){
        System.out.println("age is : "+ age);
        System.out.println("name is : "+name);
    }

    public static void main(String[] args) {
        // carting a class instance
        defaultConstructor1 obj = new defaultConstructor1();  // at the run time default constructor automatic call
        obj.show();
    }
}
