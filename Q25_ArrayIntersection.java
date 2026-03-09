/*
 * Q25: Intersection of Two Arrays (unique elements)
 * Input: nums1=[1,2,2,1], nums2=[2,2] → Output: [2]
 * 
 * Approach: Use HashSet for O(1) lookups.
 * Time Complexity: O(m + n) | Space: O(m + n)
 */

import java.util.HashSet;
import java.util.Arrays;

public class Q25_ArrayIntersection {

    public static int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();
        for (int num : nums1) set1.add(num);

        HashSet<Integer> resultSet = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                resultSet.add(num);
            }
        }

        int[] result = new int[resultSet.size()];
        int i = 0;
        for (int num : resultSet) result[i++] = num;
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(intersection(new int[]{1,2,2,1}, new int[]{2,2})));       // [2]
        System.out.println(Arrays.toString(intersection(new int[]{4,9,5}, new int[]{9,4,9,8,4})));   // [4,9]
    }
}
