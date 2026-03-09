/*
 * Q23: Move Zeros to End (in-place)
 * Input: [0,1,0,3,12] → Output: [1,3,12,0,0]
 * 
 * Approach: Two-pointer — move non-zero elements forward, fill rest with 0.
 * Time Complexity: O(n) | Space: O(1)
 */

import java.util.Arrays;

public class Q23_MoveZeros {

    public static void moveZeroes(int[] nums) {
        int insertPos = 0;

        // Move all non-zero elements forward
        for (int num : nums) {
            if (num != 0) {
                nums[insertPos++] = num;
            }
        }

        // Fill remaining positions with zeros
        while (insertPos < nums.length) {
            nums[insertPos++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {0, 1, 0, 3, 12};
        moveZeroes(nums1);
        System.out.println(Arrays.toString(nums1)); // [1,3,12,0,0]

        int[] nums2 = {0};
        moveZeroes(nums2);
        System.out.println(Arrays.toString(nums2)); // [0]
    }
}
