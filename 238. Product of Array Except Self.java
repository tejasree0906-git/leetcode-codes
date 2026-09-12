
class Solution {
    public int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int prefix[] = new int[n];   // prefix[i] = product of all elements before index i
        int suffix[] = new int[n];   // suffix[i] = product of all elements after index i
        int ans[] = new int[n];      // final result array

        // Base case: no elements before index 0, so prefix product is 1
        prefix[0] = 1;
        for (int i = 1; i < n; i++)
        {
            // prefix[i] = product of all elements to the left of i
            prefix[i] = prefix[i - 1] * arr[i - 1];
        }

        // Base case: no elements after the last index, so suffix product is 1
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--)
        {
            // suffix[i] = product of all elements to the right of i
            suffix[i] = suffix[i + 1] * arr[i + 1];
        }

        // Multiply prefix and suffix products to get result excluding self
        for (int i = 0; i < n; i++)
        {
            ans[i] = prefix[i] * suffix[i];
        }

        return ans;
    }
}
