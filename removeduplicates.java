import java.util.HashSet;
import java.util.Set;

public class removeduplicates {
    public static int findDuplicates(int arr[]) {
        Set<Integer> uniqueElements = new HashSet<>();
        int index = 0;

        // Add elements to HashSet and maintain unique elements in the array
        for (int num : arr) {
            if (uniqueElements.add(num)) { // Only add new unique elements
                arr[index++] = num;
            }
        }
        return index; // Return the count of unique elements
    }

    public static void main(String[] args) {
        int arr[] = {1, 1, 2, 2, 3, 4, 5, 5};
        int k = findDuplicates(arr);
        System.out.println("The array after removing duplicate elements is:");
        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
