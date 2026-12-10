package Instance_Block;
/*
    In this program we check first execute instance block and after that
    instance Variable, and constructor and then main methodS
 */
public class InstanceWithmethod {

    // creating instance block
    {
        System.out.println("Instance Block");
    }

    // creating a instance variable
    int x = m1();

    // creating a local method or user define method
    int m1(){
        System.out.println("Method called");
        return 0;
    }

    // creating zero parameter constructor
    InstanceWithmethod(){
        System.out.println("Constructor Invoked");
    }

    static void main(String[] args) {
        // creating a class object
        InstanceWithmethod obj = new InstanceWithmethod();
        System.out.println("main method called");
    }
}
