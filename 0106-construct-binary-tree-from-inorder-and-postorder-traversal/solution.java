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
    private HashMap<Integer, Integer > map  ; 
    private int posIndex  ; 
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (postorder == null || postorder.length  == 0) return null;
        posIndex = postorder.length - 1  ; 
        map = new HashMap<>(inorder.length) ; 
        for ( int i = 0 ; i < inorder.length ; i++ ){ 
            map.put(inorder[i], i) ; 
        }
        return build(postorder , 0 , postorder.length - 1) ; 
    }
    private TreeNode build(int[] postorder , int inStart , int inEnd ){ 
        if (inStart > inEnd ) return null ; 
        int rootVal = postorder[posIndex--] ; 
        TreeNode root = new TreeNode(rootVal);
        int mid = map.get(rootVal);
        root.right = build(postorder , mid + 1  , inEnd ) ; 
        root.left = build(postorder , inStart , mid - 1 ) ; 
        return root ; 
    }
}
