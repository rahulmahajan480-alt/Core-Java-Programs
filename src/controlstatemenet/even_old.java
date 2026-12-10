package controlstatemenet;

public class even_old {
    static void main(String[] args) {
        int n = -2;
        // check no is valid or not
        if(n>= 0){
            // if number is valid then check no is even or odd
            if(n % 2 == 0){
                System.out.println("Number is even ! ");
            }else {
                System.out.println("Number is odd ! ");
            }
        }else {
            System.out.println("Number is invalid ! ");
        }
    }
}
