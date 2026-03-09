/*
 * Q12: Second Smallest and Second Largest in Array
 * Input: [1,2,4,7,7,5] → Second Smallest: 2, Second Largest: 5
 * 
 * Approach: Single pass tracking first and second min/max.
 * Time Complexity: O(n) | Space: O(1)
 */

public class Q12_SecondSmallestLargest {

    public static void findSecondMinMax(int[] arr) {
        if (arr.length < 2) {
            System.out.println("Second Smallest : -1");
            System.out.println("Second Largest : -1");
            return;
        }

        int smallest = Integer.MAX_VALUE, secondSmallest = Integer.MAX_VALUE;
        int largest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            // Update smallest
            if (num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else if (num > smallest && num < secondSmallest) {
                secondSmallest = num;
            }

            // Update largest
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num < largest && num > secondLargest) {
                secondLargest = num;
            }
        }

        System.out.println("Second Smallest : " + (secondSmallest == Integer.MAX_VALUE ? -1 : secondSmallest));
        System.out.println("Second Largest : " + (secondLargest == Integer.MIN_VALUE ? -1 : secondLargest));
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 4, 7, 7, 5};
        findSecondMinMax(arr1);

        System.out.println();

        int[] arr2 = {1};
        findSecondMinMax(arr2);
    }
}
