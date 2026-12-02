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

    TreeNode prev;

    void dfs(TreeNode root){

        if(root == null){
            return;
        }

        TreeNode prev = root.right;
        root.right = root.left;
        root.left = prev;

        dfs(root.left);
        dfs(root.right);

    }

    public TreeNode invertTree(TreeNode root) {
        
        dfs(root);

        return root;
    }
}
