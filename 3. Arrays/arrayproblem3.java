public class arrayproblem3 {
    public class LinearSearch {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int target = 30;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                return true;
            }
    }
             return false;
}
//Best case: Element at first position	O(1)
//Average case:O(n)
//Worst case: Element at last position or absent	O(n)