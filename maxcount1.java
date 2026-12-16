public class maxcount1 {
    public static int findMaxConsecutive(int[] arr, int target) {
        int maxCount = 0;  // To store the maximum streak
        int currentCount = 0;  // To count the current streak

        for (int num : arr) {
            if (num == target) {
                currentCount++;  // Increment streak if the element matches the target
                maxCount = Math.max(maxCount, currentCount);  // Update max streak
            } else {
                currentCount = 0;  // Reset streak if the element does not match
            }
        }

        return maxCount;
    }

    public static void main(String[] args) {
        int[] binaryArray = {1, 1, 0, 1, 1, 1, 0, 0, 1};
        System.out.println("Maximum consecutive 1's: " + findMaxConsecutive(binaryArray, 1));
        System.out.println("Maximum consecutive 0's: " + findMaxConsecutive(binaryArray, 0));
    }
}
