public class arrayproblem8 {
    public static void main(String[] args){
        int arr[]={10,20,15,30,25,40};
        System.out.println("Unsorted elements:");
        for(int i=0;i<arr.length;i++){
                if (arr[i] > arr[i + 1]) {
                System.out.println(arr[i]);
            }
        }
    }
}
//Time: O(n) – compares neighboring elements.
// Space: O(1) – no extra array is created.