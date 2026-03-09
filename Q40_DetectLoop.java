/*
 * Q40: Detect Loop in Linked List
 * Input: [3,2,0,-4], pos=1 → Output: true (cycle at index 1)
 * 
 * Approach: Floyd's Cycle Detection — slow (1 step) and fast (2 steps) pointers.
 * Time Complexity: O(n) | Space: O(1)
 */

public class Q40_DetectLoop {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) return false;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        // Example 1: [3,2,0,-4] with cycle at pos=1
        ListNode n1 = new ListNode(3);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(0);
        ListNode n4 = new ListNode(-4);
        n1.next = n2; n2.next = n3; n3.next = n4;
        n4.next = n2; // cycle back to node at index 1
        System.out.println("Has cycle: " + hasCycle(n1)); // true

        // Example 2: No cycle
        ListNode a = new ListNode(1);
        System.out.println("Has cycle: " + hasCycle(a)); // false
    }
}
