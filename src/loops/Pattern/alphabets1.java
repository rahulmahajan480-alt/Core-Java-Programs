package loops.Pattern;

public class alphabets1 {
    static void main(String[] args) {
        int n = 10;
        for(int i = 0; i <= n; i++){
            for (int j = 0; j < n; j++){
                System.out.print((char)(65+i)+" ");
            }
            System.out.println("");
        }
    }
}
