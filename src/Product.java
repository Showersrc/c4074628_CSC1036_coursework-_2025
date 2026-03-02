 public class Product {
    public enum productType {
        Boiled,
        Chewy,
        Chocolate
    }

    private String name;
    private int pricePence;
    private int packSize;
    private int unitsSold;
    private productType type;


   public Product(String name, int pricePence, int packSize, int unitsSold, productType type){
        this.name = name;
        this.pricePence = pricePence;
        this.packSize = packSize;
        this.unitsSold = unitsSold;
        this.type = type;
   }

   public String getName() {
        return name;
    }

    public int getPrice() {
        return pricePence ;
    }

     public int getSize() {
        return packSize;
    }


     public productType getType() {
        return type;
    }

     public int getUnitsSold() {
        return unitsSold;
    }


     @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", pricePence=" + pricePence +
                ", packSize=" + packSize +
                ", unitsSold=" + unitsSold +
                ", type=" + type +
                '}';
    }
 }


// why two constructors
// does the private (access modifier) in front of the string variables matter?
// Do I need to encapsulate the fields?



