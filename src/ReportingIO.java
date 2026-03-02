//import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

 public class ReportingIO {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Reporting reporting = new Reporting();
    private static Confectioner currentConfectioner = null;


    static void main(String[] args) {
        while (true) {
            System.out.println("\nHello, Welcome to Sweetshop Reporting");
            System.out.println("---------------------------------------");
            System.out.println("""
                    1. Enter confectioner data
                    2. Enter product data
                    3. List all confectioners
                    4. List all products by a confectioner
                    5. Reporting statistics
                    6. Exit
                    """);
            System.out.println("Enter a number from 1 to 6:\n");

            // input option values
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    enterConfectionerData();
                    break;
               case "2":
                    enterProductData();
                    break;
               case "3":
                    listAllConfectioners();
                    break;
               case "4":
                    productsByGivenConfectioner();
                    break;
               case "5":
                    reportingStatistics();
                    break;
               case "6":
                    System.out.println("Goodbye");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option");
                    break;

            }
        }

    }

    private static void enterConfectionerData() {
        System.out.println("\n Confectioner Data:");
        //String confectionerName = scanner.nextLine();

        System.out.println("Enter confectioner name:");
        String confectionerName = scanner.nextLine();

        currentConfectioner  = new Confectioner(confectionerName);
        reporting.addConfectioner(currentConfectioner);

        //reporting.addConfectioner(new Confectioner(confectionerName));

        System.out.println("Confectioner " + confectionerName + " has been added successfully");

    }


    private static void ensureConfectionerData() {
        if (reporting.getConfectioners().isEmpty()) {
            System.out.println("There are no confectioners");

            System.out.println("A confectioner must be created before adding products.");

            System.out.println("Please enter a confectioner name (Number 1) ");

            String name = scanner.nextLine();

            currentConfectioner = new Confectioner(name);
            reporting.addConfectioner(currentConfectioner);

            System.out.println("Confectioner has been added and selected.");
            return;
        }

        System.out.println( "Select a confectioner:");
        List<Confectioner> confectioners = reporting.getConfectioners();

        for (int i = 0; i < reporting.getConfectioners().size(); i++) {
            System.out.println((i + 1) + ". " + reporting.getConfectioners().get(i).getName());
        }

        //int choice = Integer.parseInt(scanner.nextLine());

        int choice;
        while (true) {
            try {
                System.out.println("Enter a number from (1-" + confectioners.size() + "): ");
                String input = scanner.nextLine();
                choice = Integer.parseInt(input);

                if (choice >= 1 && choice <= confectioners.size()) {
                    currentConfectioner = confectioners.get(choice - 1);
                    return;
                }
                System.out.println("Number not in range. Try again.");
            }  catch (NumberFormatException e) {
                System.out.println("Not a number. Try again.");
            }
        }

    }


    private static void enterProductData() {

        ensureConfectionerData();

        if (currentConfectioner == null) {
            return;
        }


        System.out.println("Adding product to:" + currentConfectioner.getName());

        System.out.println(" Product Data");

        System.out.println("Enter product name:");
        String productName = scanner.nextLine();

        System.out.println("Enter product price:");
        double productPrice; // = scanner.nextDouble();
        while (true) {
            if (scanner.hasNextDouble()) {
                productPrice = scanner.nextDouble();
                scanner.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Enter numbers only.");
                scanner.nextLine();
            }
        }


        System.out.println("Enter product pack size:");
        int productPackSize; //= scanner.nextInt();
        while (true) {
            if (scanner.hasNextInt()) {
                productPackSize = scanner.nextInt();
                scanner.nextLine();
                break;
            } else System.out.println("Invalid input. Enter numbers only for pack size (e.g. 10).");
            scanner.nextLine();
        }

        System.out.println("Enter product quantity sold:");
        int productUnitsSold; //= scanner.nextInt();
        while (true) {
            if (scanner.hasNextInt()) {
                productUnitsSold = scanner.nextInt();
                scanner.nextLine();
                break;
            } else System.out.println("Invalid input. Enter numbers only for unit sold.");
            scanner.nextLine();
        }

        Product.productType typeEnum = null;
        String typeInput;

        while (typeEnum == null) {
            System.out.println("Enter product type (Boiled, Chewy, Chocolate):");
            typeInput = scanner.nextLine().toUpperCase().trim();

            //Product.productType type = Product.productType.valueOf(typeInput);

            try {
                String formatted = typeInput.substring(0, 1).toUpperCase() + typeInput.substring(1).toLowerCase();
                typeEnum = Product.productType.valueOf(formatted);
            } catch (IllegalArgumentException | StringIndexOutOfBoundsException e) {
                System.out.println("Invalid product type!" +
                        "Please enter a valid product type (Boiled, Chewy, Chocolate)");
            }
        }

        Product product = new Product(productName, (int) productPrice ,productPackSize,productUnitsSold, typeEnum);

        currentConfectioner.addProduct(product);

        System.out.println("Product " + product.getName() + " has been added successfully");

    }



    private static void listAllConfectioners() {
        System.out.println("\nListing all confectioners ...");

      if  (reporting.getConfectioners().isEmpty()) {
            System.out.println("NO CONFECTIONERS FOUND.");
            return;
      }
      for (Confectioner confectioner : reporting.getConfectioners()) {
            System.out.println("-" + confectioner.getName());
      }

    }

    private static void productsByGivenConfectioner() {
        if  (reporting.getConfectioners().isEmpty()) {
            System.out.println("NO CONFECTIONERS FOUND.");
            return;
        }

        for (Confectioner confectioner : reporting.getConfectioners()) {


            System.out.println("\nConfectioner: " + confectioner.getName());

            List<Product> products = confectioner.getProducts();

            if (products.isEmpty()) {
                System.out.println("NO PRODUCTS AVAILABLE.");
            } else {
                    for (Product product : products) {
                    System.out.println("- Name:" + product.getName());
                    System.out.println("- Price:" + product.getPrice());
                    System.out.println("- Pack Size:" + product.getSize());
                    System.out.println("- Units Sold:" + product.getUnitsSold());
                    System.out.println("- Type:" + product.getType());
                    }
            }
        }
    }



    private static void reportingStatistics() {
        System.out.println("\nReport Statistics Menu");
        System.out.println("---------------------");
        System.out.println("1. Largest Product Revenue");
        System.out.println("2. Highest Sold Product Overall");
        System.out.println("3. Highest Threshold");
        System.out.println("Enter choice:");

        String choice =  scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.println("Enter type:");
                //Product.productType type  = Product.productType.valueOf(scanner.nextLine().toUpperCase());

                Product.productType type = null;

                while (type == null) {
                    System.out.println("Enter product type (Boiled, Chewy, Chocolate):");

                    String input =  scanner.nextLine();

                    try {
                        String formatted = input .substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
                        type = Product.productType.valueOf(formatted);
                    }

                    catch (IllegalArgumentException | StringIndexOutOfBoundsException e) {
                        System.out.println("Invalid product type!");
                    }
                }

                Confectioner best = reporting.getLargestProductRevenueType(type);

                if (best != null) {
                    int revenue = (int) reporting.calculateRevenue(best, type);
                    System.out.println("Top Confectioner " + best.getName());
                    System.out.println("Revenue:" + revenue);
                } else {
                    System.out.println("NO PRODUCTS AVAILABLE.");
                }
                break;

            case  "2":
                Product best1 = reporting.getHighestSoldProductsOverall();

                if (best1 != null) {
                    System.out.println("\n" +
                            "Most Sold Product:");
                    System.out.println("Name:" + best1.getName());
                    System.out.println("Price:" + best1.getPrice());
                    System.out.println("Pack Size:" + best1.getSize());
                    System.out.println("Units Sold:" + best1.getUnitsSold());
                    System.out.println("Type:" + best1.getType());
                } else {
                    System.out.println("NO PRODUCTS AVAILABLE.");
                }
                break;

            case "3":
                System.out.println("Enter unit threshold");
                int threshold = scanner.nextInt();
                scanner.nextLine();

                boolean found = false;

                List<Product> products = reporting.highestThreshold(threshold);

                for (Product product : products ) {
                    if (product.getUnitsSold() >= threshold ){
                    System.out.println("Name: " + product.getName());
                    System.out.println(" Price: " + product.getPrice());
                    System.out.println("Pack Size:" + product.getSize());
                    System.out.println(" Units Sold:" + product.getUnitsSold());
                    System.out.println(" Type:" + product.getType());
                    System.out.println("-----------------");

                    found = true;
                    }

                }

                if(!found) {
                    System.out.println("No products found above this threshold.");
                }
                break;

            default:
                System.out.println("Invalid choice!");
                break;
        }
    }
}







