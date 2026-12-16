public class targetSum {
    public static int CountTarget(int arr[],int target){
        int count=0;
        for(int i=0;i<arr.length;i++){
            int currsum=0;
            for(int j=i;j<arr.length;j++){
                currsum+=arr[j];
                if(currsum==target){
                    count++;
                }

            }
        }
        return count;

    }
    public static void main(String[] args) {
        int arr[]={1, 2, 3, 1, 1, 1};
        int target=3;
        System.out.println(CountTarget(arr, target));

    }
    
}
