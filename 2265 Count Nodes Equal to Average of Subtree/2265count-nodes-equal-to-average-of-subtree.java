class Solution {
    // Counts nodes where node.val equals the average of its subtree
    private int result = 0;

    public int averageOfSubtree(TreeNode root) {
        postOrder(root);
        return result;
    }

    /**
     * Post-order DFS that returns {sum, count} of the subtree rooted at `node`.
     * We need children's data before we can compute the parent's average,
     * so we recurse first (post-order) and combine on the way back up.
     */
    private int[] postOrder(TreeNode node) {
        // Base case: an empty subtree contributes 0 to sum and 0 to count
        if (node == null) {
            return new int[]{0, 0};
        }

        // Recurse into left and right subtrees first
        int[] left = postOrder(node.left);
        int[] right = postOrder(node.right);

        // Combine: total sum and total node count for THIS subtree
        int sum = left[0] + right[0] + node.val;
        int count = left[1] + right[1] + 1; // +1 for the current node

        // Integer division automatically floors the average
        if (sum / count == node.val) {
            result++;
        }

        // Pass this subtree's {sum, count} up to the parent
        return new int[]{sum, count};
    }
}