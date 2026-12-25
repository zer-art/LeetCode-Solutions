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
    private List<List<Integer>> res  = new ArrayList<>(); 
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer> temp = new ArrayList<>(); 
        path(root , 0 , targetSum , temp ) ;
        return res ; 
    }
    public  void path(TreeNode root , int sum , int targetSum , List<Integer> temp ){ 
        if (root == null ) return ;
        sum += root.val ; 
        temp.add(root.val) ;
        if (root.right == null && root.left == null ){ 
            if (sum == targetSum ){ 
                res.add(new ArrayList<>(temp)) ; 
            }
        }
        path(root.right , sum , targetSum  , temp ) ; 
        path(root.left , sum , targetSum , temp) ; 
        temp.remove(temp.size() - 1);
    }
}
