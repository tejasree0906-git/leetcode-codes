import java.util.PriorityQueue;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int f : freq) {
            if (f > 0) heap.offer(f);
        }

        int deletions = 0;
        while (heap.size() > k) {
            deletions += heap.poll();
        }
        return deletions;
    }
}