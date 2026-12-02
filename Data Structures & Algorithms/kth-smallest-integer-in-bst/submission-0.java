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

    int k = 0, num = 0;

    void dfs(TreeNode root){

        if(root == null){
            return;
        }

        dfs(root.left);
        k--;
        if(k == 0){
            num =  root.val;
        }
        dfs(root.right);
    }
    public int kthSmallest(TreeNode root, int n) {
        
        k = n;
        dfs(root);

        return num;
    }
}
