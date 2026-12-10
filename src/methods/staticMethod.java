package methods;

class demo{
    // creating static method
    static void sum(int a, int b){
        System.out.println(a+b);
    }
    public void add(){
        sum(1,2);
    }

}
//
public class staticMethod {

    static void main(String[] args) {
        demo demo = new demo();
        demo.add();
    }
}
