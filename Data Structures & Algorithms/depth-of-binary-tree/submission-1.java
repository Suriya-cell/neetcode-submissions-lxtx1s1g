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

    int depth(TreeNode root, int depth){

        if(root == null){
            return 0;
        }

        int left = depth(root.left, depth + 1);
        int right = depth(root.right, depth + 1);

        return 1 + Math.max(left, right);
    }
    public int maxDepth(TreeNode root) {
        
        if(root == null){
            return 0;
        }

        return depth(root, 0);
    }
}
