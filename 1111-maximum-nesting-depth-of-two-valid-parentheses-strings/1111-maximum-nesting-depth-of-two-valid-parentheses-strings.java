class Solution {
    /**
     * Splits a valid parentheses string into two subsequences A and B
     * such that max(depth(A), depth(B)) is minimized.
     *
     * Key insight:
     * - At any point, matching '(' and ')' share the same "depth level".
     * - If we alternate which group gets each depth level (even depths -> A,
     *   odd depths -> B), the maximum depth in each group is roughly half
     *   the original depth. This is provably optimal because the original
     *   max depth D must be split so neither group exceeds ceil(D/2).
     *
     * Time Complexity:  O(n) — single pass over the string
     * Space Complexity: O(1) extra space (excluding output array)
     */
    public int[] maxDepthAfterSplit(String seq) {
        int n = seq.length();
        int[] answer = new int[n];

        // Tracks current nesting depth as we scan left to right
        int depth = 0;

        for (int i = 0; i < n; i++) {
            char c = seq.charAt(i);

            if (c == '(') {
                // Entering a new nesting level first, THEN assign group.
                // Odd depths go to group 1, even depths go to group 0.
                depth++;
                answer[i] = depth % 2;
            } else {
                // Assign group based on CURRENT depth (before closing),
                // since ')' closes the level it belongs to,
                // THEN step back out of that nesting level.
                answer[i] = depth % 2;
                depth--;
            }
        }

        return answer;
    }
}
