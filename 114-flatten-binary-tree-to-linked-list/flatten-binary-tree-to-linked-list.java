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
    public void dfs(TreeNode root, List<TreeNode> lst){
        if(root==null) return;
        lst.add(root);
        dfs(root.left,lst);
        dfs(root.right,lst);
    }
    public void flatten(TreeNode root) {
        if(root == null) return;
        List<TreeNode> lst=new ArrayList<>();
        dfs(root,lst);
        for(int i=0;i<lst.size()-1;i++){
            TreeNode First=lst.get(i);
            TreeNode second=lst.get(i+1);
            First.right=second;
            First.left=null;
            }
            TreeNode last=lst.get(lst.size()-1);
            last.left=null;
            last.right=null;

    }
}