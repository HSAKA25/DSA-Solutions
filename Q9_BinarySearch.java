/*
 * Q9: Binary Search
 * Problem: Find target value in a sorted array. Return index or -1.
 * Input: [1,2,3,4,5,6,7,8,9], Target: 4 → Output: 3
 * 
 * Approach: Divide search space in half each iteration.
 * Time Complexity: O(log n) | Space: O(1)
 */

import java.util.Scanner;

public class Q9_BinarySearch {

    public static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int target = 4;

        int result = binarySearch(arr, target);
        System.out.println("Index of " + target + ": " + result);
    }
}
