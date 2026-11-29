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
    int sum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        maxcal(root);
        return sum;
    }
    public int maxcal(TreeNode root){
        if(root == null) return 0;
        int lh = Math.max(0,maxcal(root.left));
        int rh = Math.max(0,maxcal(root.right));
        int currpathsum = lh + rh + root.val;
        sum = Math.max(sum,currpathsum);
        return Math.max(lh,rh) + root.val;
    }
}
