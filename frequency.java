public class frequency {  
      
    public static void main(String[] args) {  
          
        //Initialize array   
        int [] arr = new int [] {1, 2, 8, 3, 2, 2, 2, 5, 1};   
        //Array fr will store frequencies of element  
        int [] fr = new int [arr.length];  
        int visited = -1;  
        
        for(int i = 0; i < arr.length; i++){  
            int count = 1;  
            for(int j = i+1; j < arr.length; j++){  
                if(arr[i] == arr[j]){  
                    count++;  
                    //To avoid counting same element again  
                    fr[j] = visited;  
                }  
            }  
            if(fr[i] != visited)  
                fr[i] = count;  
        }  
        
        //Displays the frequency of each element present in array  
        System.out.println("---------------------");  
        System.out.println(" Element | Frequency");  
        System.out.println("---------------------");  
        for(int i = 0; i < fr.length; i++){  
            if(fr[i] != visited)  
                System.out.println("    " + arr[i] + "    |    " + fr[i]);  
        }  
        System.out.println("---------------------");  
    }  
}  


// import java.util.HashMap;

// public class FrequencyCounter {
//     public static void countFrequency(int[] arr) {
//         HashMap<Integer, Integer> frequencyMap = new HashMap<>();
//         for (int num : arr) {
//             frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
//         }
//         for (var entry : frequencyMap.entrySet()) {
//             System.out.println(entry.getKey() + ": " + entry.getValue());
//         }
//     }

//     public static void main(String[] args) {
//         int[] arr = {1, 2, 2, 3, 4, 4, 4, 5};
//         countFrequency(arr);
//     }
// }
