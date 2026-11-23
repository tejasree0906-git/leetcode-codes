class ProductOfNumbers {
    private List<Integer> list = new ArrayList<>();

    public ProductOfNumbers() {}

    public void add(int num) {
        list.add(num);
    }

    public int getProduct(int k) {
        int product = 1;
        int n = list.size();
        for (int i = n - k; i < n; i++) {
            product *= list.get(i);
            if (product == 0) return 0; // early exit
        }
        return product;
    }
}