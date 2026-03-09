/*
 * Q41: Find Middle Node of Linked List
 * Input: [1,2,3,4,5] → Output: [3,4,5] (middle is 3)
 * If two middle nodes, return the second one.
 * 
 * Approach: Slow and Fast pointer — when fast reaches end, slow is at middle.
 * Time Complexity: O(n) | Space: O(1)
 */

public class Q41_MiddleNode {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static ListNode createList(int[] arr) {
        if (arr.length == 0) return null;
        ListNode head = new ListNode(arr[0]);
        ListNode curr = head;
        for (int i = 1; i < arr.length; i++) {
            curr.next = new ListNode(arr[i]);
            curr = curr.next;
        }
        return head;
    }

    public static void printList(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        ListNode curr = head;
        while (curr != null) {
            sb.append(curr.val);
            if (curr.next != null) sb.append(",");
            curr = curr.next;
        }
        sb.append("]");
        System.out.println(sb);
    }

    public static void main(String[] args) {
        ListNode head1 = createList(new int[]{1, 2, 3, 4, 5});
        printList(middleNode(head1)); // [3,4,5]

        ListNode head2 = createList(new int[]{1, 2, 3, 4, 5, 6});
        printList(middleNode(head2)); // [4,5,6]
    }
}
