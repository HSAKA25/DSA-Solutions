/*
 * Q21: Maximum Product Subarray
 * Input: [2,3,-2,4] → Output: 6 (subarray [2,3])
 * 
 * Approach: Track both max and min product (negative * negative = positive).
 * Time Complexity: O(n) | Space: O(1)
 */

public class Q21_MaxProductSubarray {

    public static int maxProduct(int[] nums) {
        int maxProd = nums[0];
        int minProd = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // When multiplied by negative, max becomes min and vice versa
            if (nums[i] < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }

            maxProd = Math.max(nums[i], maxProd * nums[i]);
            minProd = Math.min(nums[i], minProd * nums[i]);

            result = Math.max(result, maxProd);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(maxProduct(new int[]{2, 3, -2, 4}));  // 6
        System.out.println(maxProduct(new int[]{-2, 0, -1}));     // 0
    }
}
