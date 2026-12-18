package array.operation;
/*
    # Sort Array Elements in Ascending Order
    # Also Find the Max Element in array
 */
public class SortArrayElements {
    static void main(String[] args) {
        int[] arr = {9,6,5,2,10};
        int temp;

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]) {
                    temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
           // System.out.println(arr[i]);
        }
        for(int k : arr){
            System.out.println(k);
        }
        // find the max Element in array
        System.out.println("Max Element in array is : ");
        int maxElement = 0;
        for(int z = 0; z<arr.length-1; z++){
            if(arr[z] < arr[z+1]){
                maxElement = arr[z+1];
            }
        }
        System.out.println(maxElement);
    }
}
