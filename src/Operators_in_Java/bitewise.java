package Operators_in_Java;

public class bitewise {
    static void main(String[] args) {
        int a = 100;
        int b = 5;
        System.out.println("value of a: " + a);
        System.out.println("value of b :" + b);

        // bitwise OR
        System.out.println("the value of a|b is : "+ (a|b));
        // bitwise AND
        System.out.println("the value of a&b is : "+ (a&b));

        // bitwise XOR
        System.out.println("the value of a ^ b is : "+ (a^b));

        // Bitwise compliment

        System.out.println("the value of ~a is : "+ (~a));
    }
}
