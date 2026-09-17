class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;

        // best[i] = length of the shortest valid sub-array (sum == target)
        // that ends at or before index i. Acts as a running "best so far" table.
        int[] best = new int[n];
        Arrays.fill(best, Integer.MAX_VALUE);

        int left = 0;              // left boundary of the sliding window
        int sum = 0;                // running sum of the current window [left, right]
        int ans = Integer.MAX_VALUE; // answer: min sum of lengths of two non-overlapping sub-arrays

        // Since all arr[i] >= 1, prefix sums are strictly increasing,
        // so a classic sliding window works: sum only grows as right moves,
        // and only shrinks (from the left) when it exceeds target.
        for (int right = 0; right < n; right++) {
            sum += arr[right]; // expand window by including arr[right]

            // shrink window from the left while sum exceeds target
            while (sum > target) {
                sum -= arr[left++];
            }

            if (sum == target) {
                // current window [left, right] is a valid sub-array
                int len = right - left + 1;

                // Try pairing this sub-array with the best valid sub-array
                // that ends strictly before this window starts (non-overlapping).
                if (left > 0 && best[left - 1] != Integer.MAX_VALUE) {
                    ans = Math.min(ans, best[left - 1] + len);
                }

                // update best[]: shortest valid sub-array ending at or before 'right'
                best[right] = Math.min((right > 0 ? best[right - 1] : Integer.MAX_VALUE), len);
            } else {
                // no valid sub-array ends exactly at 'right';
                // carry forward the best value found so far
                best[right] = (right > 0 ? best[right - 1] : Integer.MAX_VALUE);
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}