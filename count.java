import java.util.HashMap;

public class count {
    public static void countDigit(int arr[]){
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int k:arr){
            if(hm.containsKey(k)){
                hm.put(k, hm.get(k)+1);
            }
            else{
                hm.put(k,1);
            }

        }
        System.out.println("Element: Frequency");
        hm.forEach((key, value) -> System.out.println(key + ": " + value));
    }
    public static void main(String[] args) {
        int arr[]={1,1,2,3,2,3,4,5,63,4,5,6};
        countDigit(arr);

    }
    
}
