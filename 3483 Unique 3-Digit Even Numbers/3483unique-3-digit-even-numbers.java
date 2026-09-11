class Solution {
    private Set<Integer> results = new HashSet<>();

    public int totalNumbers(int[] digits) {
        int[] freq = new int[10];
        for (int d : digits) {
            freq[d]++;
        }

        // Build 3-digit numbers digit by digit using backtracking
        backtrack(freq, new int[3], 0);

        return results.size();
    }

    /**
     * position: which digit slot we're filling (0=hundreds, 1=tens, 2=units)
     * current: holds the digits chosen so far
     */
    private void backtrack(int[] freq, int[] current, int position) {
        // Base case: all 3 digits chosen, form the number
        if (position == 3) {
            // Validate: no leading zero, must be even
            if (current[0] != 0 && current[2] % 2 == 0) {
                int number = current[0] * 100 + current[1] * 10 + current[2];
                results.add(number);
            }
            return;
        }

        // Try placing each digit 0-9 at this position
        for (int d = 0; d <= 9; d++) {
            if (freq[d] == 0) continue; // no copies left

            freq[d]--;              // use one copy of digit d
            current[position] = d;
            backtrack(freq, current, position + 1);
            freq[d]++;              // backtrack: restore the copy
        }
    }
}