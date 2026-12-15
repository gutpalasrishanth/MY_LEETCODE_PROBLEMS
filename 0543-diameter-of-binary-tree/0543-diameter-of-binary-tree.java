/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
Example 1:

$0 *     TreeNode left;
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
    int max=0;
    int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int l=height(root.left);
        int r=height(root.right);
        max = Math.max(l+r,max);
        return Math.max(l,r)+1;
    }
    // void pre(TreeNode root){
    //     if(root==null){
    //         return;
    //     }
    //     int left=height(root.left);
    //     int right=height(root.right);
    //     int diam=left+right;
    //     max = Math.max(max,diam);
    //     pre(root.left);
    //     pre(root.right);
    // }
    public int diameterOfBinaryTree(TreeNode root) {
        int h=height(root);
        return max;
    }
}