class Solution {
    /**
     * Returns the largest possible overlap between img1 and img2
     * after sliding one image over the other (translation only).
     *
     * Approach:
     * 1. Collect coordinates of all 1s in both images.
     * 2. For every pair of 1s (one from img1, one from img2),
     *    compute the shift (dx, dy) needed to align them.
     * 3. Count how many pairs share the same shift — that count
     *    is the overlap achieved by that particular translation.
     * 4. The maximum such count across all shifts is the answer.
     *
     * Time Complexity:  O(k1 * k2), where k1, k2 = number of 1s in img1, img2
     *                   (worst case O(n^4) when the images are dense)
     * Space Complexity: O(n^2) for the shift-count table
     */
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n = img1.length;

        // Step 1: Record positions of all 1s in each image
        List<int[]> ones1 = new ArrayList<>();
        List<int[]> ones2 = new ArrayList<>();

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (img1[row][col] == 1) ones1.add(new int[]{row, col});
                if (img2[row][col] == 1) ones2.add(new int[]{row, col});
            }
        }

        // Step 2: Set up a table to count occurrences of each (dx, dy) shift.
        // Shifts range from -(n-1) to (n-1), so we offset by (n-1)
        // to map them into valid array indices [0, 2n-2].
        int offset = n - 1;
        int[][] shiftCounts = new int[2 * n - 1][2 * n - 1];

        int maxOverlap = 0;

        // Step 3: For every pair of 1-cells, compute the shift that
        // would align them, and tally it up.
        for (int[] p1 : ones1) {
            for (int[] p2 : ones2) {
                int dx = p1[0] - p2[0] + offset;
                int dy = p1[1] - p2[1] + offset;

                shiftCounts[dx][dy]++;
                maxOverlap = Math.max(maxOverlap, shiftCounts[dx][dy]);
            }
        }

        // Step 4: The best shift gives the largest overlap
        return maxOverlap;
    }
}