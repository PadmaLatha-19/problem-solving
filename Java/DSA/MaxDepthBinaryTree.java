// Define a function to calculate the maximum depth

// Check whether the current node is null

    // If it is null, return 0

// Recursively calculate the depth of the left subtree

// Recursively calculate the depth of the right subtree

// Find the maximum of the left and right depths

// Add 1 to include the current node
class Solution {
    public int maxDepth(TreeNode root) {

        if (root == null) {
            return 0;
        }

        return 1 + Math.max(
            maxDepth(root.left),
            maxDepth(root.right)
        );
    }
}
// Return the maximum depth

