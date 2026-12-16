import java.util.Scanner;

public class ss {
    public static int FindSecondLargest(int arr[]){
        int largest=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];

            }
        }
        int ses=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=largest && arr[i]>ses){
                ses=arr[i];
            }
        }
        return ses;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        FindSecondLargest(arr);
        
    }
    
}
