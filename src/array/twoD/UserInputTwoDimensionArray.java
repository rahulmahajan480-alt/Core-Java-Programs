package array.twoD;

import java.util.Scanner;

/*
    # User Decide Array Size (Row and Column) by using scanner class.
    # Declare Array
 */
public class UserInputTwoDimensionArray {
    static void main(String[] args) {
        // create a scanner class object
        Scanner sc = new Scanner(System.in);

        // taking row and column value from user
        System.out.print("Enter row size value : ");
        int row = sc.nextInt();
        System.out.print("Enter column size value : ");
        int col = sc.nextInt();

        // declare array
        int[][] arr = new int[row][col];

        // initialized array value by using loop
        for(int i = 0; i< arr.length; i++){
            for(int j = 0; j< arr[i].length; j++){
                System.out.print("Enter array index value ("+i+","+j+") : ");
                arr[i][j] = sc.nextInt();
            }
        }

        // Print array element which is initialized
        for(int[] temp : arr){
            for(int z : temp){
                System.out.print(z+" ");
            }
            System.out.println();
        }
    }
}
