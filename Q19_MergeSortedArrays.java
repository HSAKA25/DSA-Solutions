/*
 * Q19: Merge Two Sorted Arrays (in-place into nums1)
 * Input: nums1=[1,2,3,0,0,0], m=3, nums2=[2,5,6], n=3 → Output: [1,2,2,3,5,6]
 * 
 * Approach: Start from the end of both arrays, fill nums1 from back.
 * Time Complexity: O(m + n) | Space: O(1)
 */

import java.util.Arrays;

public class Q19_MergeSortedArrays {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;      // pointer for nums1
        int j = n - 1;      // pointer for nums2
        int k = m + n - 1;  // pointer for merged position

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }

        // Copy remaining elements from nums2
        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        merge(nums1, 3, new int[]{2, 5, 6}, 3);
        System.out.println(Arrays.toString(nums1)); // [1,2,2,3,5,6]

        int[] nums2 = {1};
        merge(nums2, 1, new int[]{}, 0);
        System.out.println(Arrays.toString(nums2)); // [1]

        int[] nums3 = {0};
        merge(nums3, 0, new int[]{1}, 1);
        System.out.println(Arrays.toString(nums3)); // [1]
    }
}
