package array;
/*
    # Array Traversing by Using For Loop
    # Array Traversing by Using While LOOP
    # Array Traversing by Using Do While Loop
    # Array Traversing by Using For-Each Loop
 */
public class arrayTraversing {
    static void main(String[] args) {

        // array declaration and Initialization
        int arr[] = {1,2,3,4,5};

        // traversing or Print array element one by one
        // length keyword used for calculate length
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
        //---------While LOOP----
        System.out.println("-------------By using while Loop---------------");
        int j = 0;
        while(j < arr.length){

            System.out.println(arr[j]);
            j++;
        }

        // --------------Do while---------------

        System.out.println("--------------By using Do while Loop---------------");
        int z =0;
        do{
            System.out.println(arr[z]);
            z++;
        }while(z < arr.length);

        // ----------By Using For Each Loop--------------
        System.out.println("---------------By using FOR Each Loop---------------");
        for(int element : arr){
            System.out.println(element);
        }
    }
}
