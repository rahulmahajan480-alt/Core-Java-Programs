package this_keyword;
/*
    # invoked constructor inside another constructor within same class
 */
public class ConstwithThis {
    // default constructor
    ConstwithThis() {
        System.out.println("default constructor");
    }
    ConstwithThis(int i, int j) {
        this();
        System.out.println("2 parameterised constructor");
    }
    ConstwithThis(int i, int j, int k) {
        this(40, 50);
        System.out.println("3 parameterised constructor");
    }

    static void main(String[] args) {
        ConstwithThis obj = new ConstwithThis(30,40,20);
    }

}
