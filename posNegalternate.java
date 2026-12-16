import java.util.ArrayList;
import java.util.List;

public class posNegalternate {
    public static void rearrangeArray(int[] arr) {
        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();

        // Separate positives and negatives
        for (int num : arr) {
            if (num >= 0) {
                positives.add(num); // 0 is considered positive
            } else {
                negatives.add(num);
            }
        }

        // Rearrange array
        int i = 0, posIdx = 0, negIdx = 0;
        while (posIdx < positives.size() && negIdx < negatives.size()) {
            if (i % 2 == 0) {
                arr[i++] = positives.get(posIdx++);
            } else {
                arr[i++] = negatives.get(negIdx++);
            }
        }

        // Append remaining elements from positives
        while (posIdx < positives.size()) {
            arr[i++] = positives.get(posIdx++);
        }

        // Append remaining elements from negatives
        while (negIdx < negatives.size()) {
            arr[i++] = negatives.get(negIdx++);
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, -4, -1, 4};
        rearrangeArray(arr);

        // Print the rearranged array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

