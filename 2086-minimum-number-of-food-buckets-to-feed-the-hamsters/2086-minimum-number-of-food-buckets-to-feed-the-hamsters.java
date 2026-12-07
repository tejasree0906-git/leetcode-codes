class Solution {
    public int minimumBuckets(String hamsters) {
        if (hamsters.equals("H") || hamsters.contains("HHH")
                || hamsters.startsWith("HH") || hamsters.endsWith("HH")) {
            return -1;
        }
        String s = hamsters.replace("H.H", "B");
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'B' || c == 'H') count++;
        }
        return count;
    }
}