package switchstatement;
// If the character is A, E, I, O, or U, it is a vowel; otherwise, consonant. It is not case-sensitive.
public class Vowel_or_Consonant {
    static void main(String[] args) {

        // variable declaration and initialization
        char ch = 'O';
        // switch statement
        switch (ch) {
            case 'a' : System.out.println("Vowel");
            break;
            case 'e' : System.out.println("Vowel");
            break;
            case 'i' : System.out.println("Vowel");
            break;
            case 'o' : System.out.println("Vowel");
            break;
            case 'u' : System.out.println("Vowel");
            break;

            case 'A' : System.out.println("Vowel");
            break;
            case 'E' : System.out.println("Vowel");
            break;
            case 'I' : System.out.println("Vowel");
            break;
            case 'O' : System.out.println("Vowel");

            break;
            case 'U' : System.out.println("Vowel");

            break;
            default : System.out.println("Consonant");
        }
    }
}
