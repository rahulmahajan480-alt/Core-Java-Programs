package array.threeD;
/*
    # 1. Declare 3-D(Three Dimensional) Array.
    # 2. Initialized 3-D array.
 */
public class DeclarationAndInitial {
    static void main(String[] args) {

        // 3-D Array Declaration and Initialization
        int[][][] arr = {{{1,3},{4,9}},{{7,9},{5,8}}};

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                for(int k=0;k<arr[i][j].length;k++){
                    System.out.print("("+i +j+k+")");
                }
                System.out.println("");
            }
            System.out.println("");
        }

    }
}
