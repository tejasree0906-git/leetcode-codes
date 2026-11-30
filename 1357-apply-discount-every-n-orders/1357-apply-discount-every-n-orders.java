class Cashier {
    private final int n, discount;
    private final int[] price = new int[201];   // product ids are 1..200
    private int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) price[products[i]] = prices[i];
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        long bill = 0;
        for (int i = 0; i < product.length; i++) bill += (long) price[product[i]] * amount[i];
        return count % n == 0 ? bill * (100 - discount) / 100.0 : bill;
    }
}