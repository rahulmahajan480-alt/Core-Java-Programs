package Operators_in_Java;

public class increment_Operator {
    static void main(String[] args) {
        int a = 10;
        int b = 5;

        System.out.println(a);
        // pre increment

        ++a;
        System.out.println(a);

        // post increment current value used in expression first
        a++;
        System.out.println("b is : " + b++);
        System.out.println(a);
    }
}
