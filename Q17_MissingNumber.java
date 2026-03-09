/*
 * Q17: Missing Number
 * Given array of n distinct numbers in range [0, n], find the missing one.
 * Input: [3,0,1] → Output: 2
 * 
 * Approach: Use sum formula: expected_sum - actual_sum = missing number
 * Time Complexity: O(n) | Space: O(1)
 */

public class Q17_MissingNumber {

    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int num : nums) actualSum += num;
        return expectedSum - actualSum;
    }

    // Alternative: XOR approach
    public static int missingNumberXOR(int[] nums) {
        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xor ^= i ^ nums[i];
        }
        return xor;
    }

    public static void main(String[] args) {
        System.out.println(missingNumber(new int[]{3, 0, 1}));              // 2
        System.out.println(missingNumber(new int[]{0, 1}));                 // 2
        System.out.println(missingNumber(new int[]{9,6,4,2,3,5,7,0,1}));   // 8
    }
}
