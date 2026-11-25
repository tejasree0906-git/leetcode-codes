import java.util.*;

class Solution {
    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length, mx = 0;
        for (int v : nums) mx = Math.max(mx, v);
        int[] sa = new int[n], rnk = new int[n], tmp = new int[n], sa2 = new int[n];
        int[] cnt = new int[Math.max(mx + 1, n) + 1];

        for (int i = 0; i < n; i++) cnt[nums[i]]++;
        for (int i = 1; i <= mx; i++) cnt[i] += cnt[i - 1];
        for (int i = n - 1; i >= 0; i--) sa[--cnt[nums[i]]] = i;
        rnk[sa[0]] = 0;
        for (int i = 1; i < n; i++)
            rnk[sa[i]] = rnk[sa[i - 1]] + (nums[sa[i]] != nums[sa[i - 1]] ? 1 : 0);
        int classes = rnk[sa[n - 1]] + 1;

        for (int k = 1; k < n && classes < n; k <<= 1) {
            int p = 0;
            for (int i = n - k; i < n; i++) sa2[p++] = i;
            for (int i = 0; i < n; i++) if (sa[i] >= k) sa2[p++] = sa[i] - k;
            Arrays.fill(cnt, 0, classes + 1, 0);
            for (int i = 0; i < n; i++) cnt[rnk[i]]++;
            for (int i = 1; i < classes; i++) cnt[i] += cnt[i - 1];
            for (int i = n - 1; i >= 0; i--) sa[--cnt[rnk[sa2[i]]]] = sa2[i];
            tmp[sa[0]] = 0;
            for (int i = 1; i < n; i++) {
                int a = sa[i - 1], b = sa[i];
                int ra = a + k < n ? rnk[a + k] : -1;
                int rb = b + k < n ? rnk[b + k] : -1;
                tmp[b] = tmp[a] + ((rnk[a] == rnk[b] && ra == rb) ? 0 : 1);
            }
            int[] t = rnk; rnk = tmp; tmp = t;
            classes = rnk[sa[n - 1]] + 1;
        }

        // Kasai: lcp[r] = LCP(sa[r-1], sa[r])
        int[] rank = new int[n], lcp = new int[n + 1];
        for (int i = 0; i < n; i++) rank[sa[i]] = i;
        for (int i = 0, h = 0; i < n; i++) {
            if (rank[i] > 0) {
                int j = sa[rank[i] - 1];
                while (i + h < n && j + h < n && nums[i + h] == nums[j + h]) h++;
                lcp[rank[i]] = h;
                if (h > 0) h--;
            } else h = 0;
        }

        int ans = n;
        for (int r = 0; r < n; r++) {
            int need = Math.max(r > 0 ? lcp[r] : 0, r + 1 < n ? lcp[r + 1] : 0) + 1;
            if (need <= n - sa[r]) ans = Math.min(ans, need);
        }
        return ans;
    }
}