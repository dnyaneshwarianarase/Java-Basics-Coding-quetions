public class rotateGroup {
    public static void droattation(int arr[],int d){
        for(int i=0;i<arr.length;i=i+d){
            int n=arr.length;
            int left=i;
            int right=Math.min(i+d-1, n-1);
            int temp;

            while (left<right) {
                temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                right--;;
                left++;
                
                
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        int d=3;
        droattation(arr, d);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
    
}
