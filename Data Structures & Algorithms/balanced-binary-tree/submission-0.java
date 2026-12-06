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
    boolean isBalanced = true;
    public boolean isBalanced(TreeNode root) {
        balance(root);
        return this.isBalanced;
    }

    public int balance(TreeNode root){
        if(root == null){
            return 0;
        }
        int left = balance(root.left);
        int right = balance(root.right);

        if(Math.abs(left - right) > 1){
            this.isBalanced = false;
        }

        int max = Math.max(left,right) + 1;

        return max;
    }
}
