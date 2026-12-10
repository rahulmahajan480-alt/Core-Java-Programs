package loops.whileloop;

public class reverse {
    static void main(String[] args) {
        int num = 456, rev = 0, last_digit;
        while(num != 0)
        {
            last_digit = num % 10;

            rev = rev * 10 + last_digit;

            num = num / 10;
        }
        System.out.println("Reversed  number : " + rev);
    }
}
