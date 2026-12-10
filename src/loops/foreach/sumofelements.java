package loops.foreach;

public class sumofelements {
    static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        int sum = 0;
        for(int elements : arr){
            sum += elements;
        }
        System.out.println("sum of array elements are: "+ sum);
    }
}
