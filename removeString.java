import java.util.ArrayList;
import java.util.Arrays;

public class removeString {
    public static String[] removes(String arr[]) {
        ArrayList<String> newArray = new ArrayList<>();
        
        // Check for duplicates and add only unique elements
        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < newArray.size(); j++) {
                if (arr[i].equals(newArray.get(j))) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                newArray.add(arr[i]);
            }
        }

        // Convert ArrayList to String array and return
        return newArray.toArray(new String[0]);
    }

    public static void main(String[] args) {
        String arr[] = {"apple", "banana", "orange", "banana", "apple"};
        
        // Call the method and store the result
        String[] result = removes(arr);

        // Print the result
        System.out.println("Updated array: " + Arrays.toString(result));
    }
}
