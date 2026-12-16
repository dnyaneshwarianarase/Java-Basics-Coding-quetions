public class greaterPrior {
    public static int findCount(int arr[]){
        int count=0;
        for(int i=0;i<arr.length;i++){
            boolean isGreater=true;
            for(int j=0;j<i;j++){
                if(arr[i]<=arr[j]){
                    isGreater=false;
                    break;

                }
            }
            if(isGreater){
                count++;
            }

        }
        return count;

    }
    public static void main(String[] args) {
        int arr[]={7,4,8,2,9};
        System.out.println(findCount(arr));

    }
    
}
