package loops.forloop;

public class Matrix {
    static void main(String[] args) {
        int totalrows = 5;
        int totalcols = 5;

        // array declaring a 2d array
        int[][] matrix = new int[totalrows][totalcols];

        // for loop to fill diagonal values
        for(int row = 0, colm = 0; row < totalrows &&  colm < totalcols; row++, colm++) {
            matrix[row][colm] = 1;
        }
        //print 2-matrix
        for(int i = 0; i<totalrows; i++) {
            for(int j = 0; j<totalcols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

}
