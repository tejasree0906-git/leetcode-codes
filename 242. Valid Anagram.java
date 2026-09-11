class Solution {
    /**
     * Checks whether two strings are anagrams of each other.
     * Approach: count frequency of each character (a-z) in both strings
     * and compare the frequency arrays.
     */
    public boolean isAnagram(String s1, String s2) {

        // Anagrams must have the same length
        if (s1.length() != s2.length()) {
            return false;
        }

        // Frequency arrays for each lowercase letter (a-z)
        int count_1[] = new int[26];
        int count_2[] = new int[26];

        // Count character frequencies in s1
        for (char c : s1.toCharArray()) {
            int index = (int) c - (int) 'a';
            count_1[index]++;
        }

        // Count character frequencies in s2
        for (char c : s2.toCharArray()) {
            int index = (int) c - (int) 'a';
            count_2[index]++;
        }

        // Compare frequency counts for each letter
        for (int i = 0; i < 26; i++) {
            if (count_1[i] == count_2[i]) {
                continue; // matches, move to next letter
            } else if (count_1[i] != count_2[i]) {
                return false; // mismatch found, not an anagram
            }
        }

        // All frequency counts matched
        return true;
    }
}
