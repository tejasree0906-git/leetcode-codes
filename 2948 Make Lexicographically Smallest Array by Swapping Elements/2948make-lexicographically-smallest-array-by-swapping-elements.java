class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> nums[a] - nums[b]);

        int[] result = new int[n];
        int i = 0;
        while (i < n) {
            int j = i;
            // group consecutive (in sorted order) elements whose adjacent diff <= limit
            while (j + 1 < n && nums[idx[j + 1]] - nums[idx[j]] <= limit) {
                j++;
            }
            // indices in this group, sorted by original position
            int[] groupIndices = new int[j - i + 1];
            int[] groupValues = new int[j - i + 1];
            for (int k = i; k <= j; k++) {
                groupIndices[k - i] = idx[k];
                groupValues[k - i] = nums[idx[k]];
            }
            Arrays.sort(groupIndices);
            // groupValues already sorted ascending since idx was sorted by nums
            for (int k = 0; k < groupIndices.length; k++) {
                result[groupIndices[k]] = groupValues[k];
            }
            i = j + 1;
        }
        return result;
    }
}