class Solution {
    public int pivotIndex(int[] arr) {
        int n = arr.length;
        int leftsum[] = new int[n];   // leftsum[i] = sum of all elements before index i
        int rightsum[] = new int[n];  // rightsum[i] = sum of all elements after index i
        int index[] = new int[n];     // stores indices where leftsum == rightsum
        int k = 0;                    // pointer to fill the index array
        index[0] = -1;                // default value in case no pivot is found

        // Base case: no elements before index 0, so leftsum is 0
        leftsum[0] = 0;
        for (int i = 1; i < n; i++)
        {
            // leftsum[i] = sum of all elements to the left of i
            leftsum[i] = leftsum[i - 1] + arr[i - 1];
        }

        // Base case: no elements after the last index, so rightsum is 0
        rightsum[n - 1] = 0;
        for (int i = n - 2; i >= 0; i--)
        {
            // rightsum[i] = sum of all elements to the right of i
            rightsum[i] = rightsum[i + 1] + arr[i + 1];
        }

        // Check each index to see if left and right sums match
        for (int i = 0; i < n; i++)
        {
            if (leftsum[i] == rightsum[i])
            {
                // store the pivot index found
                index[k++] = i;
            }
        }

        // return the first pivot index found (or -1 if none)
        return index[0];
    }
}
