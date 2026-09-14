class Solution {
    /**
     * Determines if two axis-aligned rectangles overlap with positive area.
     *
     * Approach: Two rectangles overlap if and only if they overlap along
     * BOTH the x-axis and y-axis when projected onto them. This reduces
     * the 2D overlap problem to two 1D interval-overlap checks.
     *
     * For two 1D intervals [a1, a2] and [b1, b2] to overlap with positive length:
     *   a1 < b2 AND b1 < a2
     * (strict inequality ensures merely touching edges don't count as overlap)
     *
     * Time Complexity:  O(1) - constant number of comparisons
     * Space Complexity: O(1) - no extra space used
     *
     * @param rec1 first rectangle as [x1, y1, x2, y2] (bottom-left, top-right)
     * @param rec2 second rectangle as [x1, y1, x2, y2]
     * @return true if the rectangles overlap with positive area, false otherwise
     */
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        // Check x-axis projections overlap: rec1's left < rec2's right AND rec2's left < rec1's right
        boolean xOverlap = rec1[0] < rec2[2] && rec2[0] < rec1[2];

        // Check y-axis projections overlap: rec1's bottom < rec2's top AND rec2's bottom < rec1's top
        boolean yOverlap = rec1[1] < rec2[3] && rec2[1] < rec1[3];

        // Rectangles overlap only if both projections overlap
        return xOverlap && yOverlap;
    }
}