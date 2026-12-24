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
/* class Solution {
    int md ; 
    public int maxDepth(TreeNode root) {
        if (root == null ) return 0 ; 
        md = Integer.MIN_VALUE  ;    
        calDepth(root,1) ; 
        return md ; 
    }

    public void calDepth(TreeNode root , int depth ){ 
        if(root == null ) return  ; 
        if (root.left == null && root.right == null){ 
            md = (md > depth) ? md : depth ; 
            return ;
        }
        
        if (root.right != null) calDepth(root.right , depth + 1 ); 
        if (root.left != null) calDepth(root.left , depth + 1 ); 
    }
} */

class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
