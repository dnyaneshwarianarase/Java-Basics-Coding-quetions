import java.util.ArrayList;
import java.util.Arrays;

public class Addone {
    public static int[] addOne(int[] digits) {
        int n = digits.length;

        // Traverse the array from the last digit
        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                // No carry needed
                digits[i]++;
                return digits;
            }
            // Set current digit to 0 and continue the carry
            digits[i] = 0;
        }

        // If all digits were 9, we need to add an extra 1 at the beginning
        int[] result = new int[n + 1];
        result[0] = 1;
        return result;
    }

    public static void main(String[] args) {
        int[] digits1 = {1, 2, 4};
        int[] digits2 = {9, 9, 9};

        System.out.println("Input: " + Arrays.toString(digits1));
        System.out.println("Output: " + Arrays.toString(addOne(digits1)));

        System.out.println("Input: " + Arrays.toString(digits2));
        System.out.println("Output: " + Arrays.toString(addOne(digits2)));
    }
}
