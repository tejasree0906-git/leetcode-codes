import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] pse = new int[n], nse = new int[n];   // min: strict left, non-strict right
        int[] pge = new int[n], nge = new int[n];   // max: strict left, non-strict right
        Deque<Integer> st = new ArrayDeque<>();

        // Previous smaller (strictly smaller)
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) st.pop();
            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear();
        // Next smaller or equal
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] > nums[i]) st.pop();
            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        st.clear();
        // Previous greater (strictly greater)
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] <= nums[i]) st.pop();
            pge[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear();
        // Next greater or equal
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] < nums[i]) st.pop();
            nge[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            long maxCount = (long) (i - pge[i]) * (nge[i] - i);
            long minCount = (long) (i - pse[i]) * (nse[i] - i);
            sum += (maxCount - minCount) * nums[i];
        }
        return sum;
    }
}