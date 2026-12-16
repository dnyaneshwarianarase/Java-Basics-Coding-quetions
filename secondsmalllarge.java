import java.util.*;

//  class SecondSmallestLargest {

//     public static void findSecondSmallestLargest(int[] arr) {
//         // Convert array to a set to remove duplicates
//         Set<Integer> set = new TreeSet<>();
//         for (int num : arr) {
//             set.add(num);
//         }

//         // Convert set back to a sorted array
//         List<Integer> sortedList = new ArrayList<>(set);

//         // Check if we have enough elements
//         if (sortedList.size() < 2) {
//             System.out.println("Not enough unique elements to determine second smallest or second largest.");
//             return;
//         }

//         // Get second smallest and second largest
//         int secondSmallest = sortedList.get(1); // Element at index 1
//         int secondLargest = sortedList.get(sortedList.size() - 2); // Element at second last index

//         System.out.println("Second Smallest: " + secondSmallest);
//         System.out.println("Second Largest: " + secondLargest);
//     }

//     public static void main(String[] args) {
//         int[] arr = {4, 2, 2, 8, 5, 5, 7, 8,8,1};

//         findSecondSmallestLargest(arr);
//     }
// }
import java.io.*;
class Test
{
static private int secondSmallest(int[] arr, int n)
{
	if (n < 2)
	{
		return -1;
	}
	int small = Integer.MAX_VALUE;
	int second_small = Integer.MAX_VALUE;
	int i;
	for (i = 0; i < n; i++)
	{
	   if (arr[i] < small)
	   {
		  second_small = small;
		  small = arr[i];
	   }
	   else if (arr[i] < second_small && arr[i] != small)
	   {
		  second_small = arr[i];
	   }
	}
   return second_small;
}
static private int secondLargest(int[] arr, int n)
{
	if(n<2)
	return -1;
	int large = Integer.MIN_VALUE;
	int second_large = Integer.MIN_VALUE;
	int i;
	for (i = 0; i < n; i++)
	{
		if (arr[i] > large)
		{
			second_large = large;
			large = arr[i];
		}

		else if (arr[i] > second_large && arr[i] != large)
		{
			second_large = arr[i];
		}
	}
	return second_large;
}

public static void main(String[] args)
{
	int[] arr = {1, 2, 4, 7, 7, 5};
	int n = arr.length;
		int sS = secondSmallest(arr, n);
		int sL = secondLargest(arr, n);
	System.out.println("Second smallest is "+sS);
	System.out.println("Second largest is "+sL);
}

}
