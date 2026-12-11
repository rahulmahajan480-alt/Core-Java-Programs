package array.twoD;
/*
    # Case
    1. After Array Declaration, we initialized array elements.
    2. Array Declaration and initialization in single step.
 */
public class arraydec {
    static void main(String[] args) {
        // array declaration
        //  first square bracket used for row and second used for column
        int[][] arr = new int[3][4];

        // Array Initialization after declaration
        arr[0][0] = 1;
        arr[0][1] = 2;
        arr[0][2] = 3;
        arr[0][3] = 4;

        arr[1][0] = 10;
        arr[1][1] = 20;
        arr[1][2] = 30;
        arr[1][3] = 40;

        arr[2][0] = 100;
        arr[2][1] = 200;
        arr[2][2] = 300;
        arr[2][3] = 400;

        // 2. Array Declaration and initialization

        int[][] arry = {{10,20,30,40},{1,2,3,4},{100,200,300,400}};

    }
}
