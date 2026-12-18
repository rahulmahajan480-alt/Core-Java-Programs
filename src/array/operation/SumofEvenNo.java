package array.operation;

public class SumofEvenNo {
    static void main(String[] args) {
        // create a array elements
        int[] arr = {1,2,3,4,5};
        int evenSum = 0;

        for(int temp : arr){
            if(temp%2==0){
                evenSum+=temp;
            }
        }
        System.out.println(evenSum);
    }
}
