// Java program to count maximum consecutive
// 1's in a binary array.
public class maxconseone {
    
    // Returns count of maximum consecutive 1's
    // in binary array arr[0..n-1]
    static int getMaxLength(int arr[], int n)
    {
        int count = 0; // Initialize count
        int result = 0; // Initialize max
    
        for (int i = 0; i < n; i++) {
            // Reset count when 0 is found
            if (arr[i] == 0)
                count = 0;
    
            // If 1 is found, increment count
            // and update result if count becomes
            // more.
            else {
                count++; // Increase count
                result = Math.max(result, count);
            }
        }
    
        return result;
    }
    
    // Driver method
    public static void main(String[] args)
    {
        int arr[] = {1, 1, 0, 0, 1, 0, 1, 0, 1, 1, 1, 1};
        int n = arr.length;
        
        System.out.println(getMaxLength(arr, n));
    }
}

