public class sumOfdigit {
    // Method to calculate the digit root using the formula
    public static int digitRoot(int num) {
        if (num == 0) {
            return 0; // If the number is 0, the result is 0
        }
        
        int result = num % 9; // Calculate num modulo 9
        
        // Check if result is 0 and num is not 0
        if (result == 0) {
            return 9; // If result is 0, return 9 (digit root for numbers like 9, 18, 27, etc.)
        } else {
            return result; // Otherwise, return the calculated result
        }
    }

    public static void main(String[] args) {
        int number = 123; // Example number
        int result = digitRoot(number); // Get the digit root
        System.out.println("The single digit sum of " + number + " is: " + result);
    }
}
