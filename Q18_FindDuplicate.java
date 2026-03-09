/*
 * Q18: Find Duplicate Number
 * Array of N+1 size, elements between 1 and N. Find the duplicate.
 * Input: [1,3,4,2,2] → Output: 2
 * 
 * Approach: Floyd's Cycle Detection (Tortoise and Hare)
 * Time Complexity: O(n) | Space: O(1)
 */

public class Q18_FindDuplicate {

    public static int findDuplicate(int[] nums) {
        // Phase 1: Detect cycle
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: Find entry point of cycle
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    public static void main(String[] args) {
        System.out.println(findDuplicate(new int[]{1, 3, 4, 2, 2})); // 2
        System.out.println(findDuplicate(new int[]{3, 1, 3, 4, 2})); // 3
    }
}
