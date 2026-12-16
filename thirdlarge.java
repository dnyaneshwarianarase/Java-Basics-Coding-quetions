public class thirdlarge {

    public static int findThirdLargest(int[] arr) {
        int n = arr.length;
        if (n < 3) {
            // If there are fewer than 3 elements, return -1
            return -1;
        }

        // Step 1: Find the largest element
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        // Step 2: Find the second largest element
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
        }

        // Step 3: Find the third largest element
        int thirdLargest = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > thirdLargest && arr[i] < secondLargest) {
                thirdLargest = arr[i];
            }
        }

        // If no third largest element is found, return -1
        return thirdLargest == Integer.MIN_VALUE ? -1 : thirdLargest;
    }

    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34 ,34,34,21,1};
        int result = findThirdLargest(arr);
        if (result != -1) {
            System.out.println("The third largest element is: " + result);
        } else {
            System.out.println("The third largest element does not exist.");
        }
    }
}
