import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> deg = new HashMap<>();
        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            deg.merge(p[0], 1, Integer::sum);
            deg.merge(p[1], -1, Integer::sum);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : deg.entrySet()) {
            if (e.getValue() == 1) { start = e.getKey(); break; }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int[] path = new int[m + 1];
        int idx = 0;
        stack.push(start);
        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> q = adj.get(u);
            if (q != null && !q.isEmpty()) stack.push(q.poll());
            else path[idx++] = stack.pop();     // vertices in reverse order
        }

        int[][] ans = new int[m][2];
        for (int i = 0; i < m; i++) {
            ans[i][0] = path[m - i];
            ans[i][1] = path[m - i - 1];
        }
        return ans;
    }
}