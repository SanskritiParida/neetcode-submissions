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
    TreeNode prev = null;
    TreeNode first = null;
    TreeNode middle = null;
    TreeNode last = null;
    public void recoverTree(TreeNode root) {
        inorder(root);
        if(first != null && last != null){
            swap(first,last);
        }
        else swap(first,middle);
    }
    public void inorder(TreeNode root){
        if(root == null) return;
        inorder(root.left);
        if(prev != null && prev.val > root.val){
            if(first == null){
              first = prev;
              middle = root;
            }
            else last = root;
        }
        prev = root;
        inorder(root.right);
    }
    public void swap(TreeNode n1,TreeNode n2){
        int temp = n1.val;
        n1.val = n2.val;
        n2.val = temp;
    }
}