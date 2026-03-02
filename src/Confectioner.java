import java.util.List;
import java.util.ArrayList;

 public class Confectioner {

    private String name;
    private List<Product> products;

    //private Product.productType type;

    public Confectioner(String name) {
        this.name = name;
        this.products = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Product> getProducts() {
        return products;
    }

   // public void removeDuplicateProducts() {

        //Lists<Product> unique = new ArrayList<>();

    //    for (Product p : products) {
     //     boolean found = false;
      //    for (Product p1 : unique) {
       //       if (p.getName().equalsIgnoreCase(p1))
        //      &&{
       //           exists = true;
        //          break;
       //       }
       //   }
     // }
   // }

    public void addProduct(Product product) {
        if  (product == null) return;

        for (Product p : products) {
            if (p.getName().equals(product.getName())) {
                System.out.println(p.getName() + " already exists");
                return;
            }
        }
        products.add(product);
    }

    public Product getMostSoldProduct() {
        if (products.isEmpty()) {
           return null;
        }


      Product best= products.get(0);
        for(Product p : products) {
        if (p.getUnitsSold() > best.getUnitsSold()) {
            best = p;
        }

        }
        return best;

    }

    public double getTotalRevenue(Product.productType type) {
        double totalRevenue = 0;
        for (Product p : products) {
            if (p.getType() == type){
                totalRevenue += p.getUnitsSold()* p.getPrice();
            }
        }
        return totalRevenue;
    }

    public List<Product> getProductsAboveTarget(int target) {
        List<Product> result = new ArrayList<>();
        for (Product p : products)
            if (p.getUnitsSold() >= target) {
                result.add(p);
            }

        return result;
    }

    @Override
    public String toString() {
       return "Confectioner{" +
               "name='" + name + '\'';
    }
 }

