public class arrayproblem5 {
    public static void main(String[] args){
        int arr []={10,20,-30,-40,50,-60};{
            int positivesum=0;
            int negativesum=0;
            for(int i=0;i<arr.length;i++){
                if(arr[i]>0){
                    positivesum+=arr[i];
                }
                else{
                    negativesum+=arr[i];
                }
            }
            System.out.println("Sum of positive elements: " + positivesum);
            System.out.println("Sum of negative elements: " + negativesum);

        }
        
    }
}
