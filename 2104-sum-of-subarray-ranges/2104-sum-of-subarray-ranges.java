import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfMax(nums) - sumOfMin(nums);
    }

    private long sumOfMax(int[] nums) {
        int n = nums.length;
        Deque<Integer> st = new ArrayDeque<>();
        long total = 0;
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || nums[st.peek()] < nums[i])) {
                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                total += (long) nums[mid] * (mid - left) * (i - mid);
            }
            st.push(i);
        }
        return total;
    }

    private long sumOfMin(int[] nums) {
        int n = nums.length;
        Deque<Integer> st = new ArrayDeque<>();
        long total = 0;
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || nums[st.peek()] > nums[i])) {
                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                total += (long) nums[mid] * (mid - left) * (i - mid);
            }
            st.push(i);
        }
        return total;
    }
}