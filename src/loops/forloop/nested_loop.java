package loops.forloop;

public class nested_loop {
    static void main(String[] args) {

        for(int i = 1; i <= 3; i++){
            for(int j = 1; j <= 3; j++){
                System.out.println("outer loop value "+ i + " " + "Inner loop value " + j);
            }
        }
    }
}
