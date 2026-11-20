class Solution {
    public int maxSelectedElements(int[] nums) {
        int max = 0;
        for (int x : nums) max = Math.max(max, x);
        int[] cnt = new int[max + 2];
        for (int x : nums) cnt[x]++;

        int best = 1, pa = 0, pb = 0; // pa: run ending at v-1 using value v-1; pb: using v-2 raised
        for (int v = 1; v <= max + 1; v++) {
            int a = cnt[v] >= 1 ? 1 + Math.max(pa, pb) : 0;
            int b = 0;
            if (cnt[v - 1] >= 1) {
                int prev = Math.max(pb, cnt[v - 1] >= 2 ? pa : 0);
                b = 1 + prev;
            }
            best = Math.max(best, Math.max(a, b));
            pa = a;
            pb = b;
        }
        return best;
    }
}