class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[1_000_001];
        java.util.Arrays.fill(pos, -1);
        for (int i = 0; i < nums.length; i++) pos[nums[i]] = i;

        for (int[] op : operations) {
            int from = op[0], to = op[1];
            pos[to] = pos[from];
            pos[from] = -1;
        }
        // rebuild result from the final positions
        for (int v = 1; v <= 1_000_000; v++) {
            if (pos[v] != -1) nums[pos[v]] = v;
        }
        return nums;
    }
}