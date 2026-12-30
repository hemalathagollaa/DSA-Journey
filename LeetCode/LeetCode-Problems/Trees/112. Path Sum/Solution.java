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
    static int sum=0;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null){
            return false;
        }
        return sum(root,0,targetSum);
    }
    boolean sum(TreeNode root,int s,int targetSum){
          
          if(root.left==null && root.right==null){
            return s+root.val==targetSum;
          }
          if(root.left!=null && sum(root.left,s+root.val,targetSum)){
           return true;
          }if(root.right!=null && sum(root.right,s+root.val,targetSum)){
           return true;
          }
          return false;
    }
}
