
public class arrayproblem3 {

    public static boolean linearSearch(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int target = 30;

        boolean result = linearSearch(arr, target);

        if (result) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }
    }
}
                               //OR
/*
public class LinearSearch {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int target = 30;
        int index = -1;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
 */
/*Time Complexity
Situation	Complexity
Best case: Element at first position	O(1)
Average case	O(n)
Worst case: Element at last position or absent	O(n)
Space Complexity: O(1)
 */