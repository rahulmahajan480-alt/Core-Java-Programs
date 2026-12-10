package Operators_in_Java;

public class AssignmentOperator {
    static void main(String[] args) {
        int a = 10;
        int b = 20;

        //compound assignment
        a+=b;
        System.out.println("Value of a (a+b): " + a);

        a-= b;
        System.out.println("Value of a (a-b):" + a);

        a *= 20;
        System.out.println("value of a (a*b): " + a);

        a /= 10;
        System.out.println("value of a (a/b) : " + a);

        a %= 20;
        System.out.println("value of a (a%b): " + a);
    }
}
