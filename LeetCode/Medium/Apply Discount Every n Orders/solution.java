class Cashier {

    private int n;
    private int discount;
    private int customerCount;
    private Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += priceMap.get(product[i]) * amount[i];
        }

        if (customerCount % n == 0) {
            bill -= (bill * discount) / 100.0;
        }

        return bill;
    }
}