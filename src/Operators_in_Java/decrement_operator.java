package Operators_in_Java;

public class decrement_operator {
    static void main(String[] args) {
        int a = 5;
        int b = 10;

        // before decrement
        System.out.println("value of a is : "+ a);
        System.out.println("value of b is : "+ b);

        //pre decrement
        --a;
        System.out.println("value of a : "+a);

        // post decrement first used current value in expression

        b--;

        System.out.println("value of a  : " + b);

        System.out.println("value of b : " +b--);
        System.out.println("value of b : "+b);
    }
}
