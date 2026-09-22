class Solution {
    int k, n;
    int[] nums;
    int[] total;
    int[][] cnt;

    public int[] resultArray(int[] nums, int k, int[][] queries) {
        this.nums = nums.clone();
        this.k = k;
        this.n = nums.length;
        total = new int[4 * n];
        cnt = new int[4 * n][k];
        build(1, 0, n - 1);

        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int idx = queries[i][0], val = queries[i][1], start = queries[i][2], x = queries[i][3];
            update(1, 0, n - 1, idx, val);
            int[] merged = suffixQuery(1, 0, n - 1, start);
            result[i] = merged[x + 1];
        }
        return result;
    }

    void build(int node, int l, int r) {
        if (l == r) { total[node] = nums[l] % k; cnt[node][nums[l] % k] = 1; return; }
        int mid = (l + r) >>> 1;
        build(2 * node, l, mid);
        build(2 * node + 1, mid + 1, r);
        pull(node);
    }

    void update(int node, int l, int r, int idx, int val) {
        if (l == r) {
            nums[l] = val;
            int v = val % k;
            total[node] = v;
            int[] c = new int[k]; c[v] = 1; cnt[node] = c;
            return;
        }
        int mid = (l + r) >>> 1;
        if (idx <= mid) update(2 * node, l, mid, idx, val);
        else update(2 * node + 1, mid + 1, r, idx, val);
        pull(node);
    }

    void pull(int node) {
        int lt = total[2 * node], rt = total[2 * node + 1];
        total[node] = (lt * rt) % k;
        int[] lc = cnt[2 * node], rc = cnt[2 * node + 1];
        int[] res = new int[k];
        for (int x = 0; x < k; x++) res[x] = lc[x];
        for (int r = 0; r < k; r++) if (rc[r] != 0) res[(lt * r) % k] += rc[r];
        cnt[node] = res;
    }

    // whole node [total, cnt...]
    int[] whole(int node) {
        int[] res = new int[k + 1];
        res[0] = total[node];
        System.arraycopy(cnt[node], 0, res, 1, k);
        return res;
    }

    // suffix starting at 'start' within [l,r]
    int[] suffixQuery(int node, int l, int r, int start) {
        if (start <= l) return whole(node);
        int mid = (l + r) >>> 1;
        if (start > mid) return suffixQuery(2 * node + 1, mid + 1, r, start);
        int[] leftPart = suffixQuery(2 * node, l, mid, start);
        int[] rightWhole = whole(2 * node + 1);
        return combine(leftPart, rightWhole);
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
}