package Instance_Block;

public class InstanceVariable {
    // creating instance Variable
    int a;
    int b;

    // creating instance block
    {
        System.out.println("Instance Block");
        // initialized instance variable value
        a = 20;
        b = 40;
    }

    // creating class constructor
    InstanceVariable(){
        System.out.println("constructor Invoked");
    }
    static void main(String[] args) {
        // creating class instance
        InstanceVariable obj = new InstanceVariable();
        System.out.println(obj.a+" "+obj.b);

    }
}
