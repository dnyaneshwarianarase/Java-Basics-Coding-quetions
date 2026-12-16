public class Average {
    public static float findAverage(int arr[]){
        int currsum=0;
        for(int i=0;i<arr.length;i++){
            currsum+=(float)arr[i];

        }
        return currsum/arr.length;

    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
       System.out.println(findAverage(arr));
    }
    
}
