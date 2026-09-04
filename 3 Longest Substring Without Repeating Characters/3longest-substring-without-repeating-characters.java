class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        
        int low = 0;
        int high = 0;
        int maxLen = 0;

        while (high < s.length()) {
            char current = s.charAt(high);

            // Shrink: while this character is already in our window, remove from the left
            while (set.contains(current)) {
                set.remove(s.charAt(low));
                low++;
            }

            // Expand: add the current character — always runs, exactly once
            set.add(current);
            high++;

            // Update answer using the current valid window
            int currentLen = high - low;
            maxLen = Math.max(maxLen, currentLen);
        }

        return maxLen;
    }
}