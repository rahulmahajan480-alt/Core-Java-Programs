package array.twoD;
/*
    # Array Declaration with size 3,4
    # Store row + column into array
    # print store value by using enhance for loop
 */
public class TwoDArrayIPrint {
    static void main(String[] args) {
        // declare array 3x4
        //  first square bracket used for row and second used for column
        int[][] arr = new int[3][4];

        // by using for loop we traverse array elements
        for(int row = 0; row <arr.length; row++){
            for(int col = 0; col <arr[row].length; col++){  //
                // we store row + col value into array
                arr[row][col]= row + col;
            }
        }

        // Print resultant array
        for(int[] temp : arr){
            for(int var : temp){
                System.out.print(var+ " ");
            }
            System.out.println();
        }

    }
}
