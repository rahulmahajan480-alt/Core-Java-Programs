package array.threeD;
/*
    # Print 3D Array Elements
    1. declare and initialized array elements
    2. Print array elements by using enhance for loop
 */
public class PrintArray {
    static void main(String[] args) {
        int[][][] arr = {
                            { {2,4},{7,6} },
                            { {5,8},{3,1} }
                        };
        // print array elements

        for(int[][] temp : arr){
            for(int[] var : temp){
                for(int var2 : var){
                    System.out.print(var2 + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

        // other way to print array elements
        System.out.println("---------------- other way to print array elements ---------------");
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                for(int k = 0; k < arr[i][j].length; k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
