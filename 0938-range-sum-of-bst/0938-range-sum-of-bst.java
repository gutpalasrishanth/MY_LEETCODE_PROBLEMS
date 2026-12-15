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
    int s=0;
    void ans(TreeNode root, int low, int high){
        if(root==null){
            return ;
        }
        if(root.val>=low && root.val<=high){
            s+=root.val;
        }
        ans(root.right,low,high);
        ans(root.left,low,high);
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        ans(root,low,high);
        return s;
    }
}