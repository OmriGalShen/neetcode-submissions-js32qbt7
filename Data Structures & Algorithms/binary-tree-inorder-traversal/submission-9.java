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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root != null) {
            dfs(root, result);
        }
        return result;
    }

    private void dfs(TreeNode node, List<Integer> result) {
        if (node.left != null) {
            dfs(node.left, result);
        }
        result.add(node.val);
        if (node.right != null) {
            dfs(node.right, result);
        }
    }
}