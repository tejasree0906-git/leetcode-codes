class Solution {
    public String kthDistinct(String[] arr, int k) {
        String[] sorted = arr.clone();
        Arrays.sort(sorted);

        Set<String> unique = new HashSet<>();
        int n = sorted.length;
        for (int i = 0; i < n; i++) {
            boolean samePrev = i > 0 && sorted[i].equals(sorted[i - 1]);
            boolean sameNext = i < n - 1 && sorted[i].equals(sorted[i + 1]);
            if (!samePrev && !sameNext) unique.add(sorted[i]);
        }

        for (String s : arr) {
            if (unique.contains(s) && --k == 0) return s;
        }
        return "";
    }
}