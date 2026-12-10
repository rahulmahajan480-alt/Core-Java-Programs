package array.oneD;
/*
    # we declare one-dimensional array and print
    # There are two way to declare and initialized
 */
public class arraydec {
    static void main(String[] args) {
        //1. declare array and initialization
        int[] arr ={1,2,3,4};

        //print array value
        for (int j : arr) {
            System.out.println(j);
        }
        System.out.println("second way to declare and initialized array");
        // 2. Declare array
        int[] a = new int[5];
        // initialized array
        a[0]= 10;
        a[1]= 20;
        a[2]= 30;
        a[3]= 40;
        a[4]= 50;
        for (int j : a) {
            System.out.println(j);
        }
    }
}
