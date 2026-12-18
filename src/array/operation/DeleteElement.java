package array.operation;

public class DeleteElement {
    static void main(String[] args) {
        // creating a array
        int[] arr = {1,2,3,4,5};

        int delElement = 3;

        // creating new array
        int[] afterDel = new int[arr.length-1];
        int index = 0;

        // before delection my array
        System.out.println("Before Delete Array Element :");
        for(int myarr : arr){
            System.out.println(myarr+ " ");
        }

        for(int k = 0; k < arr.length; k++){
            if(arr[k] != delElement){
                afterDel[index] = arr[k];
                index++;
            }

        }

        // print new array elements
        System.out.println("After Delete Array Element :");
        for(int temp : afterDel){
            System.out.println(temp + " ");
        }
    }
}
