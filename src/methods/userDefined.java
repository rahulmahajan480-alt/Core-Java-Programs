package methods;

public class userDefined {
    // user defined method for sum of two parameters
    public static int sum(int x, int y){
        return x + y;
    }
    // user defined method for multiplication of two parameters
    public static int multi(int x, int y){
        return x * y;
    }
    static void main(String[] args) {
        // variable declaration and initialization
        int a = 10;
        int b = 20;
        // print value and calling it side print function
        System.out.println("sum of two variable is : " + sum(a, b));
        System.out.println("Multiplication of two variable is : "  + multi(a, b));

    }
}
