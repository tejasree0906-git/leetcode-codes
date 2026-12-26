class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> s = new ArrayList<>(bulbs);
        Collections.sort(s);
        List<Integer> res = new ArrayList<>();

        int i = 0;
        while (i < s.size()) {
            int j = i;
            while (j < s.size() && s.get(j).equals(s.get(i))) j++;
            if ((j - i) % 2 == 1) res.add(s.get(i));
            i = j;
        }
        return res;
    }
}