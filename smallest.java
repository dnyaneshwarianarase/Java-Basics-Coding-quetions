import java.util.*;
public class smallest{
    public static  void smallestNum(int arr[]){
        Arrays.sort(arr);
        System.out.println(arr[0]);
    }
    public static int small(int arr[]){
        int lessNum=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<lessNum){
                lessNum=arr[i];
            }
        }
        return lessNum;
    }
    public static void main(String[] args) {
        int arr[]={10,5,7,2,3,7};
        smallestNum(arr);
        System.out.println(small(arr));

    }
}