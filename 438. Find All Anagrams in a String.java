class Solution {
    public List<Integer> findAnagrams(String s, String t) {
        List<Integer> index = new ArrayList<>();
        if (t.length() > s.length())
            return index; // edge case: t can't fit in s

        int k = t.length();
        int start = 0;
        int end = k; // end = one past the window, points to next char to slide in

        StringBuilder ss = new StringBuilder(s.substring(0, k)); // unused now, kept from earlier version

        int[] mapT = new int[26];
        for (char c : t.toCharArray()) {
            mapT[c - 'a']++; // built once, outside loop — no point rebuilding every iteration
        }

        int[] mapSS = new int[26];
        for (char c : ss.toString().toCharArray()) {
            mapSS[c - 'a']++; // build freq map for FIRST window only, before loop starts
            // needed because loop checks BEFORE sliding, so window 0 must be ready upfront
        }

        while (end <= s.length())
        // <= not < : loop checks first then slides, so last window needs one extra pass to get checked
        {
            if (isAnagram(mapSS, mapT)) {
                index.add(start); // O(26) compare only, no rebuilding — this is the optimization
            }

            if (end == s.length()) {
                break; // stop here or s.charAt(end) goes out of bounds next line
            }

            mapSS[s.charAt(end) - 'a']++;   // char entering window (at end) -> add
            mapSS[s.charAt(start) - 'a']--; // char leaving window (at start) -> remove
            // NOTE: swap these and mapSS becomes wrong — it'd describe a substring that doesn't exist

            ss.append(s.charAt(end));
            ss.deleteCharAt(0);

            start++;
            end++;
        }
        return index;
    }

    public boolean isAnagram(int[] mapSS, int[] mapT) {
        
        return Arrays.equals(mapSS, mapT); // just compares counts, no building — that's the whole optimization
    }
}
