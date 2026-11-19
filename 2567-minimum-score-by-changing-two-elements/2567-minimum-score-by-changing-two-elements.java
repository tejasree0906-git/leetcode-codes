import java.util.PriorityQueue;
import java.util.Collections;

class Solution {
    public int minimizeSum(int[] nums) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // keeps 3 smallest
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();                           // keeps 3 largest

        for (int x : nums) {
            maxHeap.offer(x);
            if (maxHeap.size() > 3) maxHeap.poll();
            minHeap.offer(x);
            if (minHeap.size() > 3) minHeap.poll();
        }

        int[] small = new int[3], large = new int[3];
        for (int i = 2; i >= 0; i--) small[i] = maxHeap.poll(); // small[0] smallest
        for (int i = 0; i < 3; i++) large[i] = minHeap.poll();  // large[2] largest

        return Math.min(large[2] - small[2],
               Math.min(large[1] - small[1], large[0] - small[0]));
    }
}