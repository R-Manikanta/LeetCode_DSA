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
    public void flatten(TreeNode root) {
        if(root == null || (root.left == null && root.right == null)){
            return;
        }
        TreeNode temp = root.right;
        if(root.left == null){
            flatten(root.right);
            return;
        }
         
        root.right = root.left;
        root.left = null;
        flatten(root.right);
        TreeNode current = root.right;
        while(current.right!=null){
            current = current.right;
        }
        current.right = temp;
        flatten(temp);
    }
}