package array.operation;
/*
    # Sum of Odd elements of array
 */
public class OldNoSum {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,34,67,84,93,45,3,57,85,};
        int sum = 0;

        for(int temp : arr){
            if(temp%2!=0){
                sum+=temp;
            }
        }
        System.out.println(sum);
    }
}
