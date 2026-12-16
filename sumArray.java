public class sumArray {
    public static int Arraysum(int arr[]){
        int currsum=0;
        for(int i=0;i<arr.length;i++){
            
            currsum=currsum+arr[i];
        }
        return currsum;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,0};
        System.out.println(Arraysum(arr));

    }
    
}
 