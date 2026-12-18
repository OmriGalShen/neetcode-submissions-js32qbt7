/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    // time: O(N)
    // space: O(1) 
    public int pairSum(ListNode head) {
        int maxSum = 0;
        ListNode slow = head, fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode curr = slow, prev = null;
        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        ListNode l1 = head, l2 = prev;
        while(l2 != null){
            int sum = l1.val + l2.val;
            maxSum = Math.max(maxSum, sum);
            l1 = l1.next;
            l2 = l2.next;
        }
        return maxSum;
    }
}