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
    int ans=0;
    void pre(TreeNode root, int low, int high){
        if(root==null){
            return;
        }
        if(root.val>=low && root.val<=high){
            ans+=root.val;
        }
        if (root.val < low){
            pre(root.right, low, high);
        }else if (root.val > high){
            pre(root.left, low, high);
        }else {
            pre(root.left, low, high);
            pre(root.right, low, high);
        }
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        pre(root,low,high);
        return ans;
    }
}