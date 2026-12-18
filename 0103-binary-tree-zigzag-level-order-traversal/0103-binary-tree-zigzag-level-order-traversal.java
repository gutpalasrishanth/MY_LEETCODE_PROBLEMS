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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        int level=0;
        while(!q.isEmpty()){
            int len=q.size();
            level++;
            ArrayList<Integer> al=new ArrayList<>();
            for(int i=0;i<len;i++){
                TreeNode rt=q.poll();
                if(rt.left!=null){
                    q.add(rt.left);
                }
                if(rt.right!=null){
                    q.add(rt.right);
                }
                if(level%2==0){
                    al.add(0,rt.val);
                }else{
                    al.add(rt.val);
                }
            }
            ans.add(al);
        }
        return ans;
    }
}