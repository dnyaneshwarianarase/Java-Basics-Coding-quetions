import java.util.*;
public class largest {
    public static void largenum(int arr[]){
        Arrays.sort(arr);
        System.out.println(arr[arr.length-1]);
    }
    public static int largeN(int arr[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest)
            {
                largest=arr[i];            
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,12,56,2,4};
        largenum(arr);
        System.out.println(largeN(arr));
    }
    
}
