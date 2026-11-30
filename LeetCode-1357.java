// 1357. Apply Discount Every n Orders
// https://leetcode.com/problems/apply-discount-every-n-orders/
// optim
class Cashier {
    int n;
    int discount;
    int[] map;
    int count = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        map = new int[201];
        for(int i=0;i<products.length;i++){
            map[products[i]]= prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0.0;

        for(int i=0;i<product.length;i++){
            bill += (amount[i])*map[product[i]];
        }
        if(count % n == 0){
            bill = bill * ((100.0 - discount)/100.0);
        }
        return bill;
    }
}

// naive
class Cashier {
    int n;
    int discount;
    int[] products;
    int[] prices;
    Map<Integer, Integer> map;
    int count = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        map = new HashMap<>();
        for(int i=0;i<products.length;i++){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0.0D;

        for(int i=0;i<product.length;i++){
            bill += (amount[i])*map.get(product[i]);
        }
        if(count % n == 0){
            bill = bill * ((100.0D - discount)/100.0D);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */