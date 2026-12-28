public class arrayproblem4 {
    public static void main(String[] args){
        int arr []={10,20,30,40,50,60};
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("Maximum element in the array is: "+max);
    }
    }
    //Complexity:
//Time: O(n) – compares each element once.
//Space: O(1) – uses only one extra variable.