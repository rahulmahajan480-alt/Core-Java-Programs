package loops.whileloop;

public class while_loop {
    static void main(String[] args) {
        int number = 8526, total = 0, lastdigit;

        while(number != 0){
            lastdigit = number % 10;

            total = total + lastdigit;
            number = number / 10;
        }
        System.out.println("Total : " + total);
    }
}
