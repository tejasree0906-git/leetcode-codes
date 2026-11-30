class Cashier {
    private final int n;
    private final double factor;                // precomputed (100 - discount) / 100
    private final int[] price = new int[201];
    private int seen = 0;                       // customers since last discount

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.factor = (100 - discount) / 100.0;
        for (int i = 0; i < products.length; i++) price[products[i]] = prices[i];
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for (int i = 0; i < product.length; i++) bill += price[product[i]] * amount[i];
        if (++seen == n) { seen = 0; bill *= factor; }
        return bill;
    }
}