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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return null;
        TreeNode curr = root;
            if(curr.val < key){     
                curr.right = deleteNode(curr.right, key);
            }else if(curr. val > key){
                curr.left = deleteNode(curr.left,key);
            }else{
                if(curr.left == null) return curr.right;
                if(curr.right == null) return curr.left;
                TreeNode bottomLeft = helper(curr.right);
                curr.val = bottomLeft.val;
                curr.right = deleteNode(curr.right, bottomLeft.val);
            }
        
        return root;
    }

    TreeNode helper(TreeNode node){
        while(node.left != null){
            node = node.left;
        }
        return node;
    }
}