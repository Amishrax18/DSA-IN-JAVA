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
    public void invertTree(TreeNode root){
        if(root==null){
            return;
        }
        TreeNode temp=root.left;
        root.left=root.right;
        root.right=temp;
        invertTree(root.left);
        invertTree(root.right);
            }
    public boolean sameTree(TreeNode p,TreeNode q){
        boolean ans;
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        if(p.val != q.val) return false;
        ans=sameTree(p.left,q.left) && sameTree(p.right,q.right);
        return ans;
    }
    public boolean isSymmetric(TreeNode root) {
        invertTree(root.left);
        boolean ans=sameTree(root.left,root.right);
        return ans;

    }
}