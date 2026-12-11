/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    // time: O(N)
    // space: O(H)
    public int kthSmallest(TreeNode root, int k) {
        TreeNode curr = root;
        Deque<TreeNode> stack = new ArrayDeque<>();
        int i = 0;
        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                curr = stack.pop();
                i++;
                if (i == k) {
                    return curr.val;
                }
                curr = curr.right;
            }
        }
        return -1;
    }
}
