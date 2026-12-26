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
    private int max  ; 
    public int maxPathSum(TreeNode root) {
        if (root != null ){ 
            if (root.left == null && root.right == null ){ 
                return root.val ; 
            }
        }
        max = Integer.MIN_VALUE ;
        maxSum( root ) ;    
        return max ;   
    }
    public int maxSum(TreeNode root ){ 
        if (root == null ) return 0 ; 
        int right = maxSum(root.right ) ; 
        int left = maxSum(root.left ) ; 
        if ( right >= 0 && left >= 0 ){ 
            max = Math.max(max , root.val + right + left ) ; 
        }else if( right < 0 && left >= 0 ){ 
            max = Math.max(max , root.val + left ) ; 
        }else if ( right >= 0 && left <  0 ) { 
            max = Math.max(max , root.val + right ) ; 
        }else { 
            max = Math.max(max , root.val ) ; 
            return root.val ;
        }
        return root.val + Math.max(right ,left)  ;
    }
}
