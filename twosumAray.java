public class twosumAray {
    public static void findIndex(int arr[],int target){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println("["+i+","+j+"]");
                }
                
            }
        }
       
    }
    public static void main(String[] args) {
        int arr[]={1, 7, 2, 15};
        int target=9;
        findIndex(arr, target);


    }
    
}
