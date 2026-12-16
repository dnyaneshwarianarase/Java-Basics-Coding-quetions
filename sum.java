public class sum {
    public static int sumAll(int arr[]){
        int curr=0;
        
        for(int i=0;i<arr.length;i++){
            curr+=arr[i];
        }
        return curr;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,10};
        System.out.println(sumAll(arr));

    }
    
}
