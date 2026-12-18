package array.operation;
/*
    # Sum os array elements
 */
public class SumofElements {
    static void main(String[] args) {
        // create a array
        int[] arr = {1,2,3,4,5};
        int sum = 0;

        //sum of Elements by using traversing
        for(int temp : arr){
            sum += temp;
        }
        System.out.println(sum);
    }
}
