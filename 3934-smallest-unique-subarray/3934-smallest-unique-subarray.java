import java.util.*;

class Solution {
    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length, sz = 1, last = 0;
        int[] len = new int[2 * n + 1], link = new int[2 * n + 1], cnt = new int[2 * n + 1];
        @SuppressWarnings("unchecked")
        HashMap<Integer, Integer>[] nx = new HashMap[2 * n + 1];
        nx[0] = new HashMap<>();
        link[0] = -1;

        for (int c : nums) {
            int cur = sz++;
            len[cur] = len[last] + 1;
            cnt[cur] = 1;
            nx[cur] = new HashMap<>();
            int p = last;
            while (p != -1 && !nx[p].containsKey(c)) { nx[p].put(c, cur); p = link[p]; }
            if (p == -1) link[cur] = 0;
            else {
                int q = nx[p].get(c);
                if (len[p] + 1 == len[q]) link[cur] = q;
                else {
                    int cl = sz++;
                    len[cl] = len[p] + 1;
                    nx[cl] = new HashMap<>(nx[q]);
                    link[cl] = link[q];
                    while (p != -1 && nx[p].get(c) == q) { nx[p].put(c, cl); p = link[p]; }
                    link[q] = link[cur] = cl;
                }
            }
            last = cur;
        }

        // propagate endpos counts, longest states first
        int[] bucket = new int[n + 2];
        for (int i = 0; i < sz; i++) bucket[len[i]]++;
        for (int i = 1; i <= n; i++) bucket[i] += bucket[i - 1];
        int[] order = new int[sz];
        for (int i = sz - 1; i >= 0; i--) order[--bucket[len[i]]] = i;
        for (int i = sz - 1; i > 0; i--) {
            int v = order[i];
            cnt[link[v]] += cnt[v];
        }

        int ans = n;
        for (int v = 1; v < sz; v++)
            if (cnt[v] == 1) ans = Math.min(ans, len[link[v]] + 1);
        return ans;
    }
}