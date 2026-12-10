package Instance_Block;
/*in this program only we check how instance block run execute run first
    and after that constructor run
 */

public class instanceBlock {
    // creating instance Block
    {
        System.out.println("instance block");
    }
    // creating a constructor
    instanceBlock(){
        System.out.println("constructor Invoked");
    }
    static void main(String[] args) {
        // creating class instance
        instanceBlock obj = new instanceBlock();

    }
}
