class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        BitSet bits = new BitSet(101);
        for (int b : bulbs) bits.flip(b);
        return bits.stream().boxed().collect(Collectors.toList());
    }
}