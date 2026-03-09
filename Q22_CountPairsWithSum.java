/*
 * Q22: Count Pairs with Given Sum
 * Input: [1,5,7,-1,5], target=6 → Output: 3
 * 
 * Approach: Use HashMap to count complements.
 * Time Complexity: O(n) | Space: O(n)
 */

import java.util.HashMap;

public class Q22_CountPairsWithSum {

    public static int countPairs(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (int num : arr) {
            int complement = target - num;
            if (map.containsKey(complement)) {
                count += map.get(complement);
            }
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countPairs(new int[]{1, 5, 7, -1, 5}, 6));          // 3
        System.out.println(countPairs(new int[]{1, 1, 1, 1}, 2));              // 6
        System.out.println(countPairs(new int[]{10, 12, 10, 15, -1}, 125));    // 0
    }
}
