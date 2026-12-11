package array.twoD;
/*
     # in this program we can add two matrix
     # only similar dimensional matrix only add
 */
public class AddMatrix {
    static void main(String[] args) {
        // declare and initialized array matrix
        int [][] matrixA ={{1,4,5},{7,2,9}};
        int [][] matrixB ={{5,9,4},{6,1,7}};

        // create a new array 2x3
        int [][] result = new int[2][3];

        // traversing matrix
        for(int i=0;i<matrixA.length;i++){
            for(int j=0;j<matrixA[i].length;j++){
                // add both matrix value by index and store in another array
                result[i][j] = matrixA[i][j]+matrixB[i][j];
            }
        }
        // now print new array
        for(int[] temp : result){
            for(int i : temp){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
