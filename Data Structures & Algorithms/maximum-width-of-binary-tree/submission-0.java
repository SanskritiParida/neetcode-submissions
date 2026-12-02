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
    class Pair{
        TreeNode node;
        int indx;
        Pair(TreeNode node,int indx){
            this.node = node;
            this.indx = indx;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root,0));
        int maxw = 0;
        while(!q.isEmpty()){
            int size = q.size();
            long min = q.peek().indx;
            long first = 0;
            long last = 0;
            for(int i = 0; i < size; i++){
                Pair p = q.poll();
                long currindx = p.indx-min;
                TreeNode n = p.node;
                if(i == 0) first = currindx;
                if(i == size -1) last = currindx;
                if(n.left != null){
                    q.offer(new Pair(n.left,(int)(2 * currindx + 1)));
                }
                if(n.right != null){
                    q.offer(new Pair(n.right,(int)(2 * currindx + 2)));
                }
            }
            maxw = Math.max(maxw,(int)(last-first+1));
        }
        return maxw;
    }
}
