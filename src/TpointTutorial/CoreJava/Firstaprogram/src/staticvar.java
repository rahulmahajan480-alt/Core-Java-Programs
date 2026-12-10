package TpointTutorial.CoreJava.Firstaprogram.src;

public class staticvar {

    // static variable
    static  int countrycounter;

    String name ;
    int dummycounter;
    static void main(String[] args) {
        // create a  instance
         staticvar obj = new staticvar();
         // assigning value to write variable

        obj.dummycounter =  10;
        obj.name ="Berlin";

        // creating second instance
        staticvar obj2 = new staticvar();
        obj2.dummycounter = 1;
        obj2.name ="india";
    }
}
