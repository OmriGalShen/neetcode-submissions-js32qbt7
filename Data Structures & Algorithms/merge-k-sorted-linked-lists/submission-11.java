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
    // def: N - lists.length, K - total nodes
    // time: O(K*log(N))
    // space: O(N)
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) {
            return null;
        }
        Queue<ListNode> minHeap =
            new PriorityQueue<>(lists.length, Comparator.comparingInt(n -> n.val));
        for (ListNode list : lists) {
            if (list != null) {
                minHeap.offer(list);
            }
        }
        ListNode dummy = new ListNode();
        ListNode curr = dummy;
        while (!minHeap.isEmpty()) {
            ListNode newNode = minHeap.poll();
            curr.next = newNode;
            curr = curr.next;
            if (newNode.next != null) {
                minHeap.offer(newNode.next);
            }
        }
        return dummy.next;
    }
}
