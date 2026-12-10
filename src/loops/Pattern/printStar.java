package loops.Pattern;

public class printStar {
    static void main(String[] args) {
        int n = 5;
        // for rows
        for(int i = 1; i <=n; i++){
            // for columns
            for(int j = 1; j <=n; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
