class Cashier {

    private Map<Integer, Integer> price;
    private int n;
    private int discount;
    private int cId;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.cId = 0;
        this.price = new HashMap<>();

        for(int i=0;i<products.length;i++){
            price.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        cId++;
        double pay = 0.0;
        for(int i=0;i<product.length;i++){
            pay += price.get(product[i]) * amount[i];
        }

        if(cId % n == 0){
            pay -= (pay*discount)/100;

        }

        return pay;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */