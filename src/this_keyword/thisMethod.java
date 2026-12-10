package this_keyword;
/*
    # by using this keyword we can call nay method inside another method
 */
public class thisMethod {
    // creating instance variable
    int age = 100;
    int eid;

    //creating methods
    void m1(){
        int age =30;
        System.out.println("this method m1");
        System.out.println("this method age:"+age);
    }
    void m2(){
        // calling m1 method by using this keyword
        this.m1();
        System.out.println("this method m2");
        System.out.println("this method age:"+this.age);
    }
    static void main(String args []) {
        thisMethod obj = new thisMethod();
        obj.m2();
    }
}
