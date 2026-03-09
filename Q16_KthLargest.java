/*
 * Q16: Kth Largest Element in Array (without sorting)
 * Input: [3,2,1,5,6,4], k=2 → Output: 5
 * 
 * Approach: Use Min-Heap of size k. The root will be the kth largest.
 * Time Complexity: O(n log k) | Space: O(k)
 */

import java.util.PriorityQueue;

public class Q16_KthLargest {

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] nums1 = {3, 2, 1, 5, 6, 4};
        System.out.println("Kth Largest (k=2): " + findKthLargest(nums1, 2)); // 5

        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        System.out.println("Kth Largest (k=4): " + findKthLargest(nums2, 4)); // 4
    }
}
