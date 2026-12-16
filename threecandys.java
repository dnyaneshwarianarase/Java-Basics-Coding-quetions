import java.util.Arrays;

public class threecandys {
    public static int topcandies(int arr[]){
        Arrays.sort(arr);
        int n=arr.length;
        return Math.max(arr[0]*arr[1]*arr[n-1], arr[n-1]*arr[n-2]*arr[n-3]);

    }
    public static void main(String args[]){
        int arr[]={-1,3,1,5,2,6};
        System.out.println(topcandies(arr));

    
    }
    
}
