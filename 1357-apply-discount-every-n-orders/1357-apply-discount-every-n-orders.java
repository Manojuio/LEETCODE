class Cashier {
    int n;
    int discount;
    int cc;
    HashMap<Integer, Integer> hm;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        hm = new HashMap<>();
        cc = 0;
        for (int i = 0; i < products.length; i++) {
            hm.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        cc++;
        double total = 0;
        for(int i = 0; i<product.length;i++){
            total += 1.0*hm.get(product[i])*amount[i];
        }
        if(cc%n==0){
            return total * ((100.0-discount)/100.0);
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */