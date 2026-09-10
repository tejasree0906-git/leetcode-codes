class Solution {
    /**
     * Merges overlapping intervals.
     * Approach: sort intervals by start time, then sweep through them,
     * merging any interval that overlaps with the current running interval.
     */
    public int[][] merge(int[][] arr) {
        // Edge case: empty or null input
        if (arr == null || arr.length == 0) {
            return new int[0][];
        }

        ArrayList<int[]> result = new ArrayList<>();

        // Sort intervals by their start value
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);

        // Initialize the current interval being merged
        int s = arr[0][0];
        int e = arr[0][1];

        for (int[] i : arr) {
            // If current interval's start is within the running interval, merge (extend end)
            if (i[0] <= e) {
                e = Math.max(e, i[1]);
            }
            // Otherwise, no overlap: save the finished interval and start a new one
            else {
                result.add(new int[]{s, e});
                s = i[0];
                e = i[1];
            }
        }

        // Add the last running interval
        result.add(new int[]{s, e});

        return result.toArray(new int[0][]);
    }
}
