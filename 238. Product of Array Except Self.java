class Solution {
    public int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            int product = 1;
            for (int j = 0; j < n; j++) {
                if (j != i) {
                    product *= arr[j];
                }
            }
            ans[i] = product;
        }
        return ans;
    }
}
