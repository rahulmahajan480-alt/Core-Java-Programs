package loops.Pattern;

public class Multiplication {
    static void main(String[] args) {
        int n = 10;
        for(int i = 2; i<= n; i++){
            System.out.println("Table of : "+i);
            for(int j = 1; j<=n;j++){
                System.out.println(i+" * "+ j+" = "+i*j);
            }
            System.out.println();
        }
    }
}
