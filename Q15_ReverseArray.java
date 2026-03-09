/*
 * Q15: Reverse an Array
 * Input: {5,4,3,2,1} → Output: {1,2,3,4,5}
 * 
 * Approach: Two-pointer swap from both ends.
 * Time Complexity: O(n) | Space: O(1)
 */

import java.util.Arrays;

public class Q15_ReverseArray {

    public static void reverse(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {5, 4, 3, 2, 1};
        reverse(arr1);
        System.out.println(Arrays.toString(arr1));

        int[] arr2 = {10, 20, 30, 40};
        reverse(arr2);
        System.out.println(Arrays.toString(arr2));
    }
}
