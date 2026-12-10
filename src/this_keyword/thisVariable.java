package this_keyword;

/*
    # using this keyword with variable
    # inside method we can use instance value without any change
 */

public class thisVariable {
    //creating instance variable
    int age =100;
    int eid;

    // create a method
    void display() {
        // creating local variable
        int age = 30;
        System.out.println("age is "+age);
        // by using this keyword we access instance variable value inside method
        System.out.println("ond age is : " +this.age);
    }

    static void main(String[] args) {
        thisVariable obj =new thisVariable();
        obj.display();
    }
}
