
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
