package constructor;
// accessing element with different variable and parameter name
public class parameterizedConstructor {
    // Declaring and initialisation of instance Variable
    int age;
    String name;
    // creating parameterized constructor with different name
    parameterizedConstructor(int a, String n){
        age=a;
        name=n;
    }

    static void main(String[] args) {
        // creating class instance and constructor invoked
        parameterizedConstructor obj = new parameterizedConstructor(12,"Jack");
        // print age and name
        System.out.println(obj.age);
        System.out.println(obj.name);
    }
}
