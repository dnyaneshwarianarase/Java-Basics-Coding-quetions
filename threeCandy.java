import java.util.Arrays;

public class threeCandy {

    public static int maxProductOptimal(int[] arr) {
        int n = arr.length;

        // If there are fewer than 3 elements, return -1
        if (n < 3) {
            return -1;
        }

        // Sort the array
        Arrays.sort(arr);

        // Maximum product can be from:
        // 1. Product of the largest three numbers
        int product1 = arr[n - 1] * arr[n - 2] * arr[n - 3];

        // 2. Product of the two smallest numbers and the largest number
        int product2 = arr[0] * arr[1] * arr[n - 1];

        // Return the maximum of the two products
        return Math.max(product1, product2);
    }

    public static void main(String[] args) {
        int[] arr = {-10, -10, 5, 2};
        System.out.println("Maximum product of a triplet: " + maxProductOptimal(arr));
    }
}

