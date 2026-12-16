public class rotateArrat {

    static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;  // Handle cases where k > n
        int[] temp = new int[k];

        // Copy first k elements to temp
        for (int i = 0; i < k; i++) {
            temp[i] = arr[i];
        }

        // Shift the rest of the elements
        for (int i = 0; i < n - k; i++) {
            arr[i] = arr[i + k];
        }

        // Copy temp elements back to array
        for (int i = 0; i < k; i++) {
            arr[n - k + i] = temp[i];
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        rotate(arr, k);
        System.out.println("Rotated array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
