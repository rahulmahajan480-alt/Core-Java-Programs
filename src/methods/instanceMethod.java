package methods;

public class instanceMethod {
    // creating instance Method with parameter
    public void sum(int a, int b){
        // instance Area
        System.out.println(a+b);
    }
    // creating instance method and instance Variable
    public void add(){
        // creating instance Variable
        int x = 5;
        int y = 10;
        // calling and invoked sum method in instance Area
        sum(x,y);
    }

    //main method and static method
    static void main(String[] args) {

        // creating object of instanceMethod class
        instanceMethod obj = new instanceMethod();
        // calling instance method with object inside static area
        obj.add();
    }

}

