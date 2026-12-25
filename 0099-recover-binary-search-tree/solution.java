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
    public void recoverTree(TreeNode root) {
        TreeNode curr = root;
        TreeNode ip = null;     // Morris predecessor (threading helper only)
        TreeNode prev = null;   // Last node visited in true inorder sequence
        TreeNode first = null;  // First swapped node (larger out-of-place node)
        TreeNode second = null; // Second swapped node (smaller out-of-place node)

        while (curr != null) {
            if (curr.left == null) {
                // No left subtree: visit curr directly
                if (prev != null && prev.val > curr.val) {
                    if (first == null) {
                        first = prev;
                    }
                    second = curr;
                }
                prev = curr;
                curr = curr.right;
            } else {
                // Find inorder predecessor (rightmost node in curr's left subtree)
                ip = curr.left;
                while (ip.right != null && ip.right != curr) {
                    ip = ip.right;
                }

                if (ip.right == null) {
                    // Create temporary thread back to curr and descend left
                    ip.right = curr;
                    curr = curr.left;
                } else {
                    // Remove thread: left subtree is finished, so visit curr now
                    ip.right = null;
                    if (prev != null && prev.val > curr.val) {
                        if (first == null) {
                            first = prev;
                        }
                        second = curr;
                    }
                    prev = curr;
                    curr = curr.right;
                }
            }
        }

        // Swap values only if two swapped nodes were actually found
        if (first != null && second != null) {
            int temp = first.val;
            first.val = second.val;
            second.val = temp;
        }
    }
}


