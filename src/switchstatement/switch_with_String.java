package switchstatement;

public class switch_with_String {
    static void main(String[] args) {
        // variable declaration and initialization
        int level = 0;
        String str = "Hello";

        // switch expression with string
        switch (str){
            case "bye - bye" : level = 1;
            break;
            case "hello" :  level = 2;
            break;
            case "bye" :  level = 3;
            break;
            case "Hello" :  level = 4;
            break;
            default :  level = 5;
            break;
        }
        System.out.println("your level is : " + level);
    }
}
