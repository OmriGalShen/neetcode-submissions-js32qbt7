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
    // time: O(N*log(N))
    // space: O(N)
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) {
            return null;
        }
        List<ListNode> list = Arrays.asList(lists);
        while (list.size() > 1) {
            List<ListNode> newList = new ArrayList<>();
            for (int i = 0; i < list.size(); i += 2) {
                ListNode newNode;
                if (i == list.size() - 1) {
                    newNode = list.get(i);
                } else {
                    newNode = merge(list.get(i), list.get(i + 1));
                }
                newList.add(newNode);
            }
            list = newList;
        }
        return list.get(0);
    }

    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode curr = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }
        curr.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}
