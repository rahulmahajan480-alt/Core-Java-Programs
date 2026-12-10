package methods;

public class factorial {
    // method declaration and user define method
    public static int fact(int n) {
        int cal = 1;
        if (n == 0 || n == 1 ) {
            return 1;
        }else{
            for(int i = 2; i<=n; i++){
                cal = cal * i;
            }
        }
        return cal;
    }
    static void main(String[] args) {
        // method calling
        int result = fact(1);
        System.out.println(result);

    }
}
