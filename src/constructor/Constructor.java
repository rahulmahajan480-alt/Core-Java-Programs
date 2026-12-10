package constructor;
// constructor Example
public class Constructor {
    // default constructor
    Constructor() {
        System.out.println("Hello");
    }
    static void main(String[] args) {
        // creating class instance
        Constructor c = new Constructor();
        // creating multiple instance of a class
        Constructor c2 = new Constructor();
        Constructor c3 = new Constructor();
        Constructor c4 = new Constructor();
    }
}
