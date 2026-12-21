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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        TreeNode curr = root;
        TreeNode lastSeen = null;
        Deque<TreeNode> stack = new ArrayDeque<>();
        while(curr != null || !stack.isEmpty()){
            if(curr != null){
                stack.push(curr);
                curr = curr.left;
            } else{
                TreeNode peek = stack.peek();
                if(peek.right != null && peek.right != lastSeen){
                    curr = peek.right;
                } else{
                    result.add(peek.val);
                    lastSeen = stack.pop();
                }
            }
        }   
        return result;
    }
}