package methods;
// function declaration and calling by using recursion method
public class FactorialRecursion {
    // create a user define method
    public static int factorial(int n) {
        // factorial of 0 and 1 is 1
        if (n == 0 || n == 1) {
            return 1;
        }
        // by using recursion method
        return n * factorial(n - 1);
    }
    static void main(String[] args) {
        // method calling
        int result = factorial(7);
        System.out.println(result);
    }
}
