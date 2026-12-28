public class Arrayproblems1 {
    public static void main(String[] args) {
       int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double average = (double) sum / arr.length;

        System.out.println("Sum of array elements: " + sum);
        System.out.println("Average of array elements: " + average);
    }
    
}
//TIME COMPLEXITY :o(n)
//SPACE COMPLEXITY : O(1)
