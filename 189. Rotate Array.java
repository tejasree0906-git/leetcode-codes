class Solution {
    /**
     * Rotates the array to the right by k steps using the "reverse" technique.
     * Approach: reverse the whole array, then reverse each of the two segments
     * that end up in the correct final split position.
     */
    public void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // handle k larger than array length

        // Step 1: reverse the entire array
        reverse(arr, 0, n - 1);

        // Step 2: reverse the first k elements (now the correctly rotated tail)
        reverse(arr, 0, k - 1);

        // Step 3: reverse the remaining n-k elements (now the correctly rotated head)
        reverse(arr, k, n - 1);
    }

    /**
     * Reverses the elements of arr between indices l and r (inclusive), in place.
     */
    public void reverse(int[] arr, int l, int r) {
        while (l < r) {
            // Swap elements at l and r
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;

            // Move pointers toward the center
            l++;
            r--;
        }
    }
}
