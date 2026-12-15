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
    int kk;
    int a;
    void ans(TreeNode root){
        if(root==null){
            return;
        }
        ans(root.left);
        kk--;
        if(kk==0){
            a=root.val;return;
        }
        ans(root.right);
    }
    public int kthSmallest(TreeNode root, int k) {
        this.kk=k;
        ans(root);
        return a;
    }
}