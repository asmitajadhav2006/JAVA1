public class arrayproblem7 {
    public static void main(String[] args){
        int arr[]={0,1,0,1,0,1,1,1,0,1,0,0,0};
        int zero=0;
        int one=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                zero++;
            }
            else{
                one++;
            }
        }
        System.out.println("Number of zeros: " + zero);
        System.out.println("Number of ones: " + one);
    }
    
}
