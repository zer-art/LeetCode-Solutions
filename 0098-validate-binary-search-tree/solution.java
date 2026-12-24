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
    private boolean flagBST = true ; 
    private Integer prev =  null ; 

    public boolean isValidBST(TreeNode root) {
        flagBST = true ;
        prev =  null ; 

        inorder(root) ; 
        return flagBST ; 

    }
    public void inorder(TreeNode root ){ 
        if (root == null ) return ; 
        inorder(root.left ) ;

        if (prev != null && root.val <= prev) {
            flagBST = false;
        }
        prev = root.val;

        inorder(root.right ) ; 
    }
}
