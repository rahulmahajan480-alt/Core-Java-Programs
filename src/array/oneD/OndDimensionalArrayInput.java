package array.oneD;
/*
    # Taking input from user
    # user decide how much array size
    # user assigns the value to array
    # Print assign value
 */

import java.util.Scanner;

public class OndDimensionalArrayInput {
    static void main(String[] args) {
        // creating a scanner class for input
        Scanner sc = new Scanner(System.in);

        System.out.print("Decide the Size of data Your want to Store: ");
        // decide array size
        int size = sc.nextInt();

        // array declaration
        int[] arr = new int[size];

        // taking data from user
        System.out.println("Enter the Array Elements : ");
        for(int i = 0; i < size; i++) {
            // taking array input
            arr[i] = sc.nextInt();
        }

        // Print array element you store in heap memory
        System.out.println("Print array elements  :");
        for(int i = 0; i < size; i++) {
            System.out.println("Index Value["+i+"] = "+ arr[i]);
        }
    }
}
