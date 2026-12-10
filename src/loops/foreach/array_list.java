package loops.foreach;

import java.util.ArrayList;

// traverse collection elements (array list)
public class array_list {
    static void main(String[] args) {
        // declare array list

        ArrayList<String> list = new ArrayList<>();
        // add elements
        list.add("rahul");
        list.add("lucky");
        list.add("amrit");
        list.add("vinay");

        // traverse array list elements
        for(String s : list){
            System.out.println(s);
        }
    }
}
