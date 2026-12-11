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
    private static class State {
        int i = 0;
        int k;
        int result = 0;
    }

    // time: O(N)
    // space: O(H)
    public int kthSmallest(TreeNode root, int k) {
        State state = new State();
        state.k = k;
        inorder(root, state);
        return state.result;
    }

    private void inorder(TreeNode node, State state) {
        if (node == null) {
            return;
        }
        inorder(node.left, state);
        state.i++;
        if (state.i == state.k) {
            state.result = node.val;
            return;
        }
        if (state.i > state.k) {
            return;
        }
        inorder(node.right, state);
    }
}
