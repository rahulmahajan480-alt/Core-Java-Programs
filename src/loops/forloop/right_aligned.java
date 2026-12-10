package loops.forloop;

public class right_aligned {
    static void main(String[] args) {
        int n = 5;
        for(int i = 1; i <= n; i++){
            // for space
            for(int j = 1; j <=n -i; j++){
                System.out.print("  "); // print Two space
            }
            // print Star
            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
