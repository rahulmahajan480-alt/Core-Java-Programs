package loops.whileloop;

import java.util.Scanner;

public class SumEven {
    static void main(String[] args) {
        int no = 8234567, total = 0, last_digit;
        while(no != 0){

            last_digit = no % 10;
            if(last_digit % 2 == 0){
                total += last_digit;
            }
            no /= 10;
        }
        System.out.println("Total : " + total);
    }
}
