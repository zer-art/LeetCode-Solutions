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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        if (root == null) return new ArrayList<>() ;

        List<List<Integer>> out = new ArrayList<>() ; 
        Queue<TreeNode> q = new ArrayDeque<>() ; 
    
        q.offer(root) ;

        while (!q.isEmpty()){ 
            int levelSize = q.size() ; 
            List currentLevel = new ArrayList<>() ; 

            for ( int i = 0 ; i <  levelSize; i++) { 
                TreeNode curr = q.remove() ; 
                currentLevel.add(curr.val) ; 
                if (curr.left != null) q.offer(curr.left);
                if (curr.right != null) q.offer(curr.right);
            }
            out.add(currentLevel) ;
        }
        Collections.reverse(out) ; 
        return out ; 
    }
}
