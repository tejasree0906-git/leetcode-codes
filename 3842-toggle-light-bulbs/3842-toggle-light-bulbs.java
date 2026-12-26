class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set = new TreeSet<>();
        for (int b : bulbs)
            if (!set.remove(b)) set.add(b);
        return new ArrayList<>(set);
    }
}