class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> seen = new HashSet<>();
        Set<String> repeated = new HashSet<>();
        for (String s : arr) {
            if (!seen.add(s)) repeated.add(s);
        }

        for (String s : arr) {
            if (!repeated.contains(s) && --k == 0) return s;
        }
        return "";
    }
}