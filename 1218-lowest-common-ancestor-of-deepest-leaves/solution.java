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
    private record Result(TreeNode node, int depth) {}

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        if (root == null) return null;
        return dfs(root, 0).node();
    }

    private Result dfs(TreeNode node, int depth) {
        if (node == null) {
            return new Result(null, depth - 1);
        }

        Result left = dfs(node.left, depth + 1);
        Result right = dfs(node.right, depth + 1);

        if (left.depth() > right.depth()) return left;
        if (right.depth() > left.depth()) return right;
        return new Result(node, left.depth());
    }
}

