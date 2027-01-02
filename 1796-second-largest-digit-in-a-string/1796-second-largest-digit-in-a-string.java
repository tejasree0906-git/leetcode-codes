class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) set.add(c - '0');
        }
        set.pollLast();
        return set.isEmpty() ? -1 : set.last();
    }
}