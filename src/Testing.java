import java.util.List;

 public class Testing {
    static void main(String[] ignoredArgs) {
       Product a  = new Product( "mint", 10,50,11, Product.productType.Chewy);
       System.out.println(a);


        Product b = new Product( "fluffy", 100,12,15, Product.productType.Chocolate);
        System.out.println(b);


       Product d = new Product( "egg", 700,26,7, Product.productType.Boiled);
       System.out.println(d);

      Confectioner c = new Confectioner( "Cadbury");
               Product p1 = new Product( "Dairy Milk", 10,50,11, Product.productType.Chewy);
               Product p2 = new Product( "Eclairs", 100,12,15, Product.productType.Chocolate);
               Product p3 = new Product( "Fudge", 700,26,100, Product.productType.Boiled);
               Product p4 = new Product("Chewy", 10, 10, 3, Product.productType.Chewy);
               Product p5 = new Product("Boiled", 10, 20, 2, Product.productType.Boiled);
               Product p6 = new Product("Chocolate", 10, 5, 4, Product.productType.Chocolate);

               c.addProduct(p1);
               c.addProduct(p2);
               c.addProduct(p3);
               c.addProduct(p4);
               c.addProduct(p5);
               c.addProduct(p6);

               Product best = c.getMostSoldProduct();

               if( best!= null) {
                   System.out.println("Most sold product:" + best.getName());
                }
                else System.out.println("No product available");
        double chewyRevenue = c.getTotalRevenue(Product.productType.Chewy);
        System.out.println("Total revenue:" + chewyRevenue);

                 double boiledRevenue = c.getTotalRevenue(Product.productType.Boiled);
                 System.out.println("Total revenue:" + boiledRevenue);

                List<Product> products = c.getProductsAboveTarget(99);
                 System.out.println("Products Above Target:" + products.size());

                 Reporting r = new Reporting();

                r.addConfectioner(c);

                 Product overallBest = r.getHighestSoldProductsOverall();
                 if ( overallBest != null )
                     System.out.println("Overall sold product:" + overallBest.getName() +
                                     "(" + overallBest.getUnitsSold() + "sold)");
                 else System.out.println("No overall sold product");

                 Confectioner bestChewy = r.getLargestProductRevenueType(Product.productType.Chewy);
                    if (bestChewy != null) {
                        System.out.println("Best Chewy confectioner:" + bestChewy.getName());
                    }
                    else System.out.println("No chewy confectioner found");
                    Confectioner bestBoiled = r.getLargestProductRevenueType(Product.productType.Boiled);if (bestBoiled != null) {
                        System.out.println("Best Boiled confectioner:" + bestBoiled.getName());
                    }
                  else System.out.println("No boiled confectioner found");

                   Confectioner bestChocolate = r.getLargestProductRevenueType(Product.productType.Chocolate);
                   if (bestChocolate != null) {
                       System.out.println("Best Chocolate confectioner:" + bestChocolate.getName());
                    }
                    else System.out.println("No chocolate confectioner found"); int threshold = 10;
             List<Product> highestThreshold = r.highestThreshold(threshold);
              System.out.println("Highest threshold >" + threshold + "units:"  + highestThreshold.size());
              for (Product p : highestThreshold) {
                  System.out.println(" - " + p.getName() + "(" + p.getUnitsSold()+ "sold)");
             }
    }

}



