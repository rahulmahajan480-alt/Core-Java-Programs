package loops.forloop;

public class left_aligned {
    static void main(String[] args) {
        // for Rows
        for(int i = 1; i<= 5; i++){
            // for Columns
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
