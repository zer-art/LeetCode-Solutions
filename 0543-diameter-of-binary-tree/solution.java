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
    int best = 0 ; 
    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root) ; 
        return best ; 
    }

    public int dfs(TreeNode root){ 
        if (root == null ) return 0 ;
        int right =dfs(root.right) ;
        int left = dfs(root.left) ;
        best = Math.max(best , right + left  ) ; 
        return 1 + Math.max( right , left ) ; 
    }
}

