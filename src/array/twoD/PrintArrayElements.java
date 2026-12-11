package array.twoD;
/*
       # Print Array Elements by using Enhance for loop
       # declaration and Initialization in single same time
 */
public class PrintArrayElements {
    static void main(String[] args) {
        // array declaration and initialization
        int[][] arra  = {
                            {1,2,3,4},
                            {10,20,30,40},
                            {50,100,200,400}
                        };
        // print array element by enhance for loop
        for(int[] temp : arra){
            for(int i : temp){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
