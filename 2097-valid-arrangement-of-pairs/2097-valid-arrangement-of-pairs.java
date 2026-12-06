import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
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

        Deque<Integer> vs = new ArrayDeque<>();
        Deque<int[]> es = new ArrayDeque<>();
        List<int[]> res = new ArrayList<>();
        vs.push(start);
        while (!vs.isEmpty()) {
            int u = vs.peek();
            Deque<Integer> q = adj.get(u);
            if (q != null && !q.isEmpty()) {
                int v = q.poll();
                vs.push(v);
                es.push(new int[]{u, v});
            } else {
                vs.pop();
                if (!es.isEmpty()) res.add(es.pop());   // edge that led into this dead end
            }
        }
        Collections.reverse(res);
        return res.toArray(new int[0][]);
    }
}