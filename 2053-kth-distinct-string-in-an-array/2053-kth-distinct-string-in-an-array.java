class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new LinkedHashMap<>();
        for (String s : arr) freq.merge(s, 1, Integer::sum);

        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            if (e.getValue() == 1 && --k == 0) return e.getKey();
        }
        return "";
    }
}