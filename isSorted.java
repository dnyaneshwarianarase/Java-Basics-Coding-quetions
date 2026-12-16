public class isSorted {
    public static boolean Sorts(int arr[]) {
        // Iterate through the array up to the second last element
        for (int i = 0; i < arr.length - 1; i++) {
            // If an element is greater than the next element, array is not sorted
            if (arr[i] > arr[i + 1]) {
                return false; // Return false as soon as we find an unsorted pair
            }
        }
        // If the loop completes, the array is sorted
        return true;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6, 10, 8};
        System.out.println(Sorts(arr)); // Should print true if the array is sorted
    }
}
