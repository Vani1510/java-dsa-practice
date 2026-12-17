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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return traversal(root, 0, targetSum);
    }

    public boolean traversal(TreeNode root, int sum, int targetSum) {
        if (root == null) {
            return false;
        }

        int currentSum = sum + root.val;

        if (root.left == null && root.right == null) {
            return currentSum == targetSum;
        }

        boolean leftHasSum = traversal(root.left, currentSum, targetSum);
        boolean rightHasSum = traversal(root.right, currentSum, targetSum);
        return leftHasSum || rightHasSum;
    }
}