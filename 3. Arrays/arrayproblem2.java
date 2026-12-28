public class arrayproblem2 {
   /*  public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int newArr[] = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int element=arr[i];
            int newElement = arr[i] * 10;
            newArr[i] = newElement; 
        }
        System.out.println("New array elements: ");
        for (int i = 0; i < newArr.length; i++) {
            System.out.print( "array element multiplied by 10 are: " + newArr[i] + " ");
        }
    }
} */
//TIME COMPLEXITY : O(n)
//SPACE COMPLEXITY : O(n) both are same because new array is created with same size as original array

public static void main(String[] args){
    int arr[]={2,4,3,3};
    for(int i=0;i<arr.length;i++){
        arr[i]=arr[i]*10;
    }
    for(int i=0;i<arr.length;i++){
        System.out.print( "New array elements: " + arr[i] + " ");
    }

}}
//TIME COMPLEXITY : O(n)
//SPACE COMPLEXITY : O(1) no new array is created so space complexity is constant