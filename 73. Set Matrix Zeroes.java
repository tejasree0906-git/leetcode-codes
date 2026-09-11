class Solution {
    /**
     * Sets entire row and column to 0 if an element is 0.
     * Approach: use two auxiliary arrays to mark which rows and columns
     * contain a zero, then do a second pass to zero out the marked ones.
     */
    public void setZeroes(int[][] arr) {
        int n = arr.length;      // number of rows
        int m = arr[0].length;   // number of columns

        // rt[i] = -1 means row i contains at least one zero
        int rt[] = new int[n];
        // ct[j] = -1 means column j contains at least one zero
        int ct[] = new int[m];
        
        // First pass: scan the matrix and mark rows/columns with a zero
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] == 0) {
                    rt[i] = -1; // mark this row
                    ct[j] = -1; // mark this column
                }
            }
        }
        
        // Second pass: zero out every cell whose row or column was marked
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (rt[i] == -1 || ct[j] == -1) {
                    arr[i][j] = 0;
                }
            }
        }
    }
}
