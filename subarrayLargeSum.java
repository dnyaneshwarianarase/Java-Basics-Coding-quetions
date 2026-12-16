

public class subarrayLargeSum{
    public static int MaxSum(int arr[]){
        int  maxs=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int curr=0;
            for(int j=i;j<arr.length;j++){
                curr+=arr[j];
                if(curr>maxs){
                    maxs=curr;
                }
            }
            

        }
        return maxs;

    }
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        // System.out.println("Enter array elements:");
        // int arr[]=new int[10];
        // for(int i=0;i<arr.length;i++){
        //     arr[i]=sc.nextInt();
        // }
        // System.out.println("Array is:");
        // for(int i=0;i<arr.length;i++){
        //     System.out.print(arr[i]+" ");
        // }

        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(MaxSum(arr));

       


    }
}