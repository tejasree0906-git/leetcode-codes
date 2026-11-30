class Cashier {
    private final int n, discount;
    private final int[] products, prices;
    private int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
    }

    // linear scan lookup: O(P) per item, fine for P <= 200
    private int priceOf(int id) {
        for (int i = 0; i < products.length; i++) if (products[i] == id) return prices[i];
        return 0;
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for (int i = 0; i < product.length; i++) bill += (double) priceOf(product[i]) * amount[i];
        if (count % n == 0) bill -= bill * discount / 100.0;
        return bill;
    }
}