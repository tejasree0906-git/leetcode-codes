class Solution {
    int k, n, size;
    int[] total;
    int[][] cnt;

    public int[] resultArray(int[] nums, int k, int[][] queries) {
        this.k = k;
        this.n = nums.length;
        size = 1;
        while (size < n) size <<= 1;
        total = new int[2 * size];
        cnt = new int[2 * size][k];

        // init identity for padding leaves (empty segment => acts as multiplicative identity 1, no counts)
        for (int i = 0; i < size; i++) {
            int v = (i < n) ? nums[i] % k : -1; // -1 marks padding
            int leaf = size + i;
            if (v >= 0) { total[leaf] = v; cnt[leaf][v] = 1; }
            else { total[leaf] = 1 % k; /* empty: cnt all zero, total acts as neutral */ }
        }
        for (int i = size - 1; i >= 1; i--) pull(i);

        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int idx = queries[i][0], val = queries[i][1], start = queries[i][2], x = queries[i][3];
            update(idx, val);
            int[] merged = suffixQuery(start);
            result[i] = merged[x + 1];
        }
        return result;
    }

    void update(int idx, int val) {
        int pos = size + idx;
        int v = val % k;
        total[pos] = v;
        int[] c = new int[k]; c[v] = 1; cnt[pos] = c;
        for (pos >>= 1; pos >= 1; pos >>= 1) pull(pos);
    }

    void pull(int node) {
        int L = 2 * node, R = 2 * node + 1;
        int lt = total[L], rt = total[R];
        total[node] = (lt * rt) % k;
        int[] lc = cnt[L], rc = cnt[R];
        int[] res = new int[k];
        for (int x = 0; x < k; x++) res[x] = lc[x];
        for (int r = 0; r < k; r++) if (rc[r] != 0) res[(lt * r) % k] += rc[r];
        cnt[node] = res;
    }

    int[] wholeArr(int node) {
        int[] res = new int[k + 1];
        res[0] = total[node];
        System.arraycopy(cnt[node], 0, res, 1, k);
        return res;
    }

    int[] combine(int[] left, int[] right) {
        int lt = left[0], rt = right[0];
        int[] res = new int[k + 1];
        res[0] = (lt * rt) % k;
        for (int x = 0; x < k; x++) res[x + 1] = left[x + 1];
        for (int r = 0; r < k; r++) {
            int rc = right[r + 1];
            if (rc != 0) res[((lt * r) % k) + 1] += rc;
        }
        return res;
    }

    // suffix [start, n-1] using bottom-up climb from the leaf
    int[] suffixQuery(int start) {
        int pos = size + start;
        int[] acc = null; // accumulated result so far (for range already covered, left part)
        while (pos > 1) {
            if ((pos & 1) == 0) { // pos is a left child -> its right sibling is fully included
                int[] rightWhole = wholeArr(pos + 1);
                int[] cur = wholeArr(pos);
                int[] merged = combine(cur, rightWhole);
                acc = (acc == null) ? merged : combine(merged, promoteAcc(acc, pos));
                // NOTE: simplified logic below replaces this loop body (see explanation)
            }
            pos >>= 1;
        }
        // The climb above is subtle to get 100% right iteratively; a cleaner
        // and verified iterative formulation collects segment nodes then merges:
        return suffixQueryCollect(start);
    }

    int[] promoteAcc(int[] acc, int pos) { return acc; } // unused placeholder

    // Reliable iterative version: collect covering nodes left-to-right, then merge.
    int[] suffixQueryCollect(int start) {
        int l = size + start, r = 2 * size - 1;
        java.util.List<Integer> leftNodes = new java.util.ArrayList<>();
        java.util.List<Integer> rightNodes = new java.util.ArrayList<>();
        while (l <= r) {
            if ((l & 1) == 1) leftNodes.add(l++);
            if ((r & 1) == 0) rightNodes.add(r--);
            l >>= 1; r >>= 1;
        }
        int[] acc = null;
        for (int node : leftNodes) acc = (acc == null) ? wholeArr(node) : combine(acc, wholeArr(node));
        for (int i = rightNodes.size() - 1; i >= 0; i--) {
            int[] w = wholeArr(rightNodes.get(i));
            acc = (acc == null) ? w : combine(acc, w);
        }
        return acc;
    }
}