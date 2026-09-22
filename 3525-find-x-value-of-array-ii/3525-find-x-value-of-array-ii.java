import java.util.function.BinaryOperator;

class Solution {

    static class Node {
        int total;
        int[] cnt;
        Node(int total, int[] cnt) { this.total = total; this.cnt = cnt; }
    }

    static class SegTree {
        int n, k;
        Node[] tree;

        SegTree(int[] arr, int k) {
            this.n = arr.length;
            this.k = k;
            tree = new Node[4 * n];
            build(1, 0, n - 1, arr);
        }

        Node leaf(int v) {
            int r = v % k;
            int[] c = new int[k];
            c[r] = 1;
            return new Node(r, c);
        }

        Node merge(Node L, Node R) {
            int total = (L.total * R.total) % k;
            int[] res = new int[k];
            System.arraycopy(L.cnt, 0, res, 0, k);
            for (int r = 0; r < k; r++) if (R.cnt[r] != 0) res[(L.total * r) % k] += R.cnt[r];
            return new Node(total, res);
        }

        void build(int node, int l, int r, int[] arr) {
            if (l == r) { tree[node] = leaf(arr[l]); return; }
            int mid = (l + r) >>> 1;
            build(2 * node, l, mid, arr);
            build(2 * node + 1, mid + 1, r, arr);
            tree[node] = merge(tree[2 * node], tree[2 * node + 1]);
        }

        void update(int node, int l, int r, int idx, int val) {
            if (l == r) { tree[node] = leaf(val); return; }
            int mid = (l + r) >>> 1;
            if (idx <= mid) update(2 * node, l, mid, idx, val);
            else update(2 * node + 1, mid + 1, r, idx, val);
            tree[node] = merge(tree[2 * node], tree[2 * node + 1]);
        }

        void update(int idx, int val) { update(1, 0, n - 1, idx, val); }

        // suffix query [start, n-1]
        Node querySuffix(int node, int l, int r, int start) {
            if (start <= l) return tree[node];
            int mid = (l + r) >>> 1;
            if (start > mid) return querySuffix(2 * node + 1, mid + 1, r, start);
            Node left = querySuffix(2 * node, l, mid, start);
            return merge(left, tree[2 * node + 1]);
        }

        Node querySuffix(int start) { return querySuffix(1, 0, n - 1, start); }
    }

    public int[] resultArray(int[] nums, int k, int[][] queries) {
        SegTree st = new SegTree(nums, k);
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int idx = queries[i][0], val = queries[i][1], start = queries[i][2], x = queries[i][3];
            st.update(idx, val);
            Node res = st.querySuffix(start);
            result[i] = res.cnt[x];
        }
        return result;
    }
}