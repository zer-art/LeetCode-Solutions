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
    private int net  ; 
    public int sumNumbers(TreeNode root) {
        if (root == null) return 0 ;  
        net = 0 ; 
        sum(root, 0) ;
        return net ; 
    }

    public void sum(TreeNode root , int sum ){ 
        if(root == null ) return ;
        sum = (sum*10 )+ root.val ; 
        if (root.right == null && root.left == null ){ 
            net += sum ; 
        }
        sum(root.right  ,sum ) ; 
        sum (root.left ,sum) ; 
        sum = (sum/10)  - root.val  ; 
    }
}
