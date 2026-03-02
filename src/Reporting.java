import java.util.List;
import java.util.ArrayList;

 public class Reporting {
    private List<Confectioner> confectioners;

    public Reporting() {
        this.confectioners = new ArrayList<>();
    }

    public void addConfectioner(Confectioner c) {
        this.confectioners.add(c);
    }

    public List<Confectioner> getConfectioners() {
        return this.confectioners;
    }

    public Product getHighestSoldProductsOverall() {
        Product best = null;

        for (Confectioner c : this.confectioners) {
            Product merchandise = c.getMostSoldProduct();
            if (merchandise == null) continue;
            if (best == null || merchandise.getUnitsSold() > best.getUnitsSold()) {
                best = merchandise;
            }
        }
        return best;
    }

    public Confectioner getLargestProductRevenueType(Product.productType product) {

        if (confectioners.isEmpty()) {
            return null;
        }

        Confectioner best1 = null;
        double highestRevenue = 0;

        for (Confectioner c : this.confectioners) {
            double revenue = c.getTotalRevenue(product);
            if (revenue> highestRevenue) {
                highestRevenue = revenue;
                best1 = c;
            }
        }
        return best1;
    }

    public List<Product> highestThreshold(int target) {
        List<Product> highestThreshold = new ArrayList<>();

        for (Confectioner c : this.confectioners) {
            highestThreshold.addAll(c.getProductsAboveTarget(target));
        }
        return highestThreshold;
    }

public double calculateRevenue(Confectioner c, Product.productType product) {
        return  c.getTotalRevenue(product);
}

}
