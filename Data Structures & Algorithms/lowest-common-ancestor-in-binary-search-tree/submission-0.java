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
    TreeNode lca;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        search(root, p, q);
        return lca;
    }

    public void search(TreeNode root, TreeNode p, TreeNode q){
        if(root == null){
            return;
        }

        this.lca = root;
        if(root.val == p.val || root.val == q.val){
            return;
        } else if (root.val < p.val && root.val < q.val ){
            search(root.right, p, q);
        } else if (root.val > p.val && root.val > q.val ){
            search(root.left, p, q);
        } else {
            return;
        }
    }
}