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
    int preInd = 0;
    // time: O(N)
    // space: O(H)
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inValToInd = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inValToInd.put(inorder[i], i);
        }
        return dfs(preorder, 0, inorder.length - 1, inValToInd);
    }

    private TreeNode dfs(int[] preorder, int l, int r, Map<Integer, Integer> inValToInd) {
        if (l > r) {
            return null;
        }
        int rootVal = preorder[preInd];
        preInd++;
        int rootInd = inValToInd.get(rootVal);

        TreeNode node = new TreeNode(rootVal);
        node.left = dfs(preorder, l, rootInd - 1, inValToInd);
        node.right = dfs(preorder, rootInd + 1, r, inValToInd);
        return node;
    }
}
