package Static_Java;
/*
    In this code we are study how we can access static variable
        # static variable is load only time in memory at class loader time
        # its value is same for all instance of a class
        # inside Static Block
        # non-static Block
     */
public class staticBlock {
    // create a static variable
    static String countryName ="India";
    static String bankName ="SBI";
    String userName;
    int age;
    int accontNo;
    static String branchName ;

    // create a static method or block
    static void Change(){
        // call static variable in side static block
        System.out.println("My Previous Bank name is : "+bankName);
        // change bank name
        bankName = "HDFC";
    }
    // create class constructor
    staticBlock( String userName, int age, int accontNo) {

        this.userName = userName;
        this.age = age;
        this.accontNo = accontNo;
    }

    //create display method
    public void display(){

        System.out.println("Bank name is : "+bankName);
        System.out.println("User name is : "+this.userName);
        System.out.println("Age is : "+this.age);
        System.out.println("Account number is : "+this.accontNo);
        System.out.println("Branch name is : "+branchName);
    }


    static void main(String[] args) {
        System.out.println(countryName);
        staticBlock b1 = new staticBlock("CHAMBA",100,1);
        staticBlock b2 = new staticBlock("Sultanpur",100,2);
        Change();
        b1.display();
        b2.display();

    }
}
