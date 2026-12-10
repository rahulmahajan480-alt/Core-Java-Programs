package loops.forloop;
// Java Program to print factorial of 5
public class factorialTest {
    static void main(String[] args) {
        // Declare an integer variable 'number' and initialize it to 5. This is the number whose factorial is to be calculated.
        int number = 0;
        // Declare an integer variable 'factorial' and initialize it to 1. This variable will hold the result of the factorial calculation.
        int factorial = 1;
        // Start a for loop with the loop variable 'i' initialized to 1
        for (int i = 1; i < number; i++) {
            factorial *= i;
        }
        // after the loop has completed, print the calculated factorial to the print
        System.out.println("factorial of : "+ number + " is "+ factorial);
    }

}

