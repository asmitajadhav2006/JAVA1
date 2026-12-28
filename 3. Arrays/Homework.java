public class Homework {
    public static void main(String[]args){
        int arr[]={10,20,30,40,50};
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            max=Math.max(max,arr[i]);
            

        }
        System.out.println("Maximum element = " + max);
    }
}
//Time and space complexity
//Time Complexity: O(n) — the loop checks every array element.
//Auxiliary Space Complexity: O(1) — only one extra variable, max, is used.