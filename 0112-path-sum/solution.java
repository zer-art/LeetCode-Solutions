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
   
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return preorder(root,0,targetSum) ; 
         
    }
    public boolean  preorder(TreeNode root , int sum ,   int target ){ 
        if (root == null ) { 
            return false ; 
        }
        sum += root.val ; 
        if (root.right == null && root.left == null){ 
            if (sum == target) {
                return true ; 
            }
        } 
        return preorder(root.left  , sum , target ) || preorder(root.right , sum ,  target ) ; 
        
    }
}
