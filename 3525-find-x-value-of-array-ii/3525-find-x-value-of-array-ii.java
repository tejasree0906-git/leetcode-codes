import java.util.*;

class Solution {
    // ───────────────────────────────────────────────────────────────
    //  Approach:
    //  Build an iterative (bottom-up) segment tree where each node
    //  stores:
    //      total   -> product of the segment's elements, mod k
    //      cnt[x]  -> number of PREFIXES of this segment whose
    //                 product mod k equals x
    //  (a "prefix of a segment" corresponds to picking a suffix-cut
    //   point of the whole array once we combine segments correctly)
    //
    //  Merging two adjacent segments L (left) then R (right):
    //      total       = (L.total * R.total) % k
    //      cnt[x]      = L.cnt[x]                          // cuts ending inside L
    //                    + Σ_r R.cnt[r] where (L.total*r)%k == x   // cuts ending inside R
    //
    //  Since every query removes a PREFIX [0 .. start-1], i.e. asks
    //  about the suffix [start, n-1], we only ever need suffix
    //  queries — never arbitrary ranges. This lets us answer a query
    //  by walking up from the leaf and merging in whole right
    //  siblings — O(log n) per query, O(k) per merge.
    //
    //  k <= 5, so all per-node arrays are tiny (O(k)).
    //  Total complexity: O((n + q) * k * log n)
    // ───────────────────────────────────────────────────────────────

    private int k, n, size;
    private int[] total;   // total[node] = product of segment mod k
    private int[][] cnt;   // cnt[node][x] = # prefixes of segment with product%k == x

    public int[] resultArray(int[] nums, int k, int[][] queries) {
        this.k = k;
        this.n = nums.length;

        // Round size up to the next power of two for a clean iterative tree
        size = 1;
        while (size < n) size <<= 1;

        total = new int[2 * size];
        cnt   = new int[2 * size][k];

        // ---- Build leaves ----
        for (int i = 0; i < size; i++) {
            int leaf = size + i;
            if (i < n) {
                int v = nums[i] % k;
                total[leaf] = v;
                cnt[leaf][v] = 1;          // single-element segment: one prefix, itself
            } else {
                // Padding leaf: acts as an "empty" segment (multiplicative identity),
                // contributes nothing to counts, total = 1 % k so it doesn't affect products
                total[leaf] = 1 % k;
            }
        }

        // ---- Build internal nodes bottom-up ----
        for (int node = size - 1; node >= 1; node--) {
            pull(node);
        }

        // ---- Process queries ----
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int idx   = queries[i][0];
            int val   = queries[i][1];
            int start = queries[i][2];
            int x     = queries[i][3];

            update(idx, val);                    // persistent update
            int[] merged = suffixQuery(start);   // [0]=total, [1..k]=cnt[0..k-1]
            result[i] = merged[x + 1];
        }
        return result;
    }

    // ─── Point update: set nums[idx] = val, then refresh ancestors ───
    private void update(int idx, int val) {
        int pos = size + idx;
        int v = val % k;

        total[pos] = v;
        int[] c = new int[k];
        c[v] = 1;
        cnt[pos] = c;

        for (pos >>= 1; pos >= 1; pos >>= 1) {
            pull(pos);
        }
    }

    // ─── Recompute a node from its two children ───
    private void pull(int node) {
        int left  = 2 * node;
        int right = 2 * node + 1;

        int lt = total[left];
        int rt = total[right];
        total[node] = (lt * rt) % k;

        int[] lc = cnt[left];
        int[] rc = cnt[right];
        int[] res = new int[k];

        // Cuts ending inside the left child carry over unchanged
        for (int x = 0; x < k; x++) res[x] = lc[x];

        // Cuts ending inside the right child get "shifted" by left's total product
        for (int r = 0; r < k; r++) {
            if (rc[r] != 0) {
                res[(lt * r) % k] += rc[r];
            }
        }
        cnt[node] = res;
    }

    // ─── Package a node's data as [total, cnt[0], cnt[1], ..., cnt[k-1]] ───
    private int[] wholeNode(int node) {
        int[] res = new int[k + 1];
        res[0] = total[node];
        System.arraycopy(cnt[node], 0, res, 1, k);
        return res;
    }

    // ─── Combine two packaged node results (left then right) ───
    private int[] combine(int[] left, int[] right) {
        int lt = left[0], rt = right[0];
        int[] res = new int[k + 1];
        res[0] = (lt * rt) % k;

        for (int x = 0; x < k; x++) res[x + 1] = left[x + 1];

        for (int r = 0; r < k; r++) {
            int rc = right[r + 1];
            if (rc != 0) {
                res[((lt * r) % k) + 1] += rc;
            }
        }
        return res;
    }

    // ─────────────────────────────────────────────────────────────
    //  Answer the suffix query [start, n-1] iteratively.
    //
    //  Standard iterative "collect boundary nodes" technique:
    //  walk l -> l+size and r -> (2*size-1) upward, peeling off
    //  whole covered nodes into two lists (left-side, right-side).
    //  Left-side nodes are already in left-to-right order; right-side
    //  nodes must be reversed before merging, since they were
    //  collected from the outside in.
    // ─────────────────────────────────────────────────────────────
    private int[] suffixQuery(int start) {
        int l = size + start;
        int r = 2 * size - 1;

        List<Integer> leftNodes = new ArrayList<>();
        List<Integer> rightNodes = new ArrayList<>();

        while (l <= r) {
            if ((l & 1) == 1) leftNodes.add(l++);   // l is a right child -> take it whole
            if ((r & 1) == 0) rightNodes.add(r--);  // r is a left child  -> take it whole
            l >>= 1;
            r >>= 1;
        }

        int[] acc = null;

        // Merge left-collected nodes in the order collected (already left-to-right)
        for (int node : leftNodes) {
            acc = (acc == null) ? wholeNode(node) : combine(acc, wholeNode(node));
        }

        // Merge right-collected nodes in REVERSE (outside-in -> inside-out)
        for (int i = rightNodes.size() - 1; i >= 0; i--) {
            int[] w = wholeNode(rightNodes.get(i));
            acc = (acc == null) ? w : combine(acc, w);
        }

        return acc;
    }
}