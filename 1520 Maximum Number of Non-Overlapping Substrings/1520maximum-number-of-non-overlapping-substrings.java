import java.util.*;

class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();

        // ---------------------------------------------------------
        // Step 1: Record the first and last occurrence of each
        // letter in the string. This tells us the minimum span
        // any substring containing that letter must cover.
        // ---------------------------------------------------------
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, -1);

        for (int i = 0; i < n; i++) {
            int c = arr[i] - 'a';
            if (first[c] == -1) first[c] = i;   // first time we see this letter
            last[c] = i;                        // keep updating -> ends up as last occurrence
        }

        // ---------------------------------------------------------
        // Step 2: For each letter, try to build the SMALLEST valid
        // window that starts at its first occurrence.
        //
        // A window is "valid" only if every letter inside it has
        // ALL of its occurrences inside it too (no partial letters).
        //
        // We expand the window's end whenever we discover a letter
        // that reaches further right than our current end.
        // If we ever find a letter whose first occurrence is BEFORE
        // our start, this window can never be valid -> discard it.
        // ---------------------------------------------------------
        List<int[]> candidates = new ArrayList<>();

        for (int c = 0; c < 26; c++) {
            int start = first[c];
            if (start == -1) continue;      // this letter doesn't exist in s

            int end = last[c];
            boolean valid = true;

            for (int j = start; j <= end; j++) {
                int cj = arr[j] - 'a';

                if (first[cj] < start) {
                    // needs an earlier start than we have -> impossible window
                    valid = false;
                    break;
                }
                // stretch the window to also cover this letter's last occurrence
                end = Math.max(end, last[cj]);
            }

            if (valid) {
                candidates.add(new int[]{start, end});
            }
        }
        // At most 26 candidates exist (one per letter), so this whole
        // step runs in O(26 * n) = O(n) time overall.

        // ---------------------------------------------------------
        // Step 3: Sort candidates so the greedy pick below naturally
        // maximizes count AND minimizes total length:
        //   - primary key: end index ascending  (finish earliest first)
        //   - tie-break:   start index descending (prefer shorter/inner window)
        // ---------------------------------------------------------
        candidates.sort((a, b) -> a[1] != b[1] ? a[1] - b[1] : b[0] - a[0]);

        // ---------------------------------------------------------
        // Step 4: Classic greedy interval scheduling — pick a
        // candidate only if it starts after the last chosen one ends.
        // ---------------------------------------------------------
        List<String> result = new ArrayList<>();
        int lastEnd = -1;

        for (int[] window : candidates) {
            int start = window[0], end = window[1];
            if (start > lastEnd) {
                result.add(s.substring(start, end + 1));
                lastEnd = end;
            }
        }

        return result;
    }
}