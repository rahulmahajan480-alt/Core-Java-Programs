package switchstatement;
//Java Switch Example where we are omitting the break statement
public class withoutbreak {
    static void main(String[] args) {
        // declaration and initialization of variable

        int number  = 30;
        // switch statement
        switch (number) {
            case 10:
                System.out.println("10");
            case 20:
                System.out.println("20");
            case 30:
                System.out.println("30");
            case 40:
                System.out.println("40");
            default:
                System.out.println("no in 10,20,30,40");
        }
    }
}
