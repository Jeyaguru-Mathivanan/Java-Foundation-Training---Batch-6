package Set2;


import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

interface Identifiable {
    String getId();
}

class Product implements Identifiable, Comparable<Product> {

    private final String sku;
    private final String name;
    private final String category;
    private int stock;
    private final int reorderLevel;

    Product(String sku, String name, String category, int stock, int reorderLevel) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.stock = stock;
        this.reorderLevel = reorderLevel;
    }

    public String getId() {return sku;}

    public String getName() {return name;}

    public String getCategory() {return category;}

    public int getStock() {return stock;}

    public int getReorderLevel() {return reorderLevel;}

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Stock cannot be negative");
        }
    }

    @Override
    public int compareTo(Product other) {
        int result = category.compareTo(other.category);
        if (result == 0) {
            result = Integer.compare(other.stock, stock);
        }
        if (result == 0) {
            result = name.compareTo(other.name);
        }
        return result;
    }

    @Override
    public String toString() {
        return sku + " | " + name + " | " + category + " | Stock: " + stock
                + " | Reorder Level: " + reorderLevel;
    }
}

class Supplier implements Identifiable {
    private final String supplierId;
    private final String supplierName;
    Supplier(String supplierId, String supplierName) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
    }

    public String getId() {return supplierId;}

    public String getSupplierName() {return supplierName;}

    @Override
    public String toString() {return supplierId + " | " + supplierName;}
}

class ProductComparator implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2) {
        return p1.getName().compareTo(p2.getName());
    }
}

class Repository<T extends Identifiable> {

    private final HashMap<String, T> data = new HashMap<>();

    public void add(T item) {data.put(item.getId(), item);}

    public T find(String id) {return data.get(id);}

    public void displayAll() {
        for (T item : data.values()) {
            System.out.println(item);
        }
    }
}

public class RetailInventoryManager {

    static HashMap<String, Product> inventory = new HashMap<>();
    static ArrayDeque<String> activityLog = new ArrayDeque<>();

    public static void addProduct(Product product) {
        if (inventory.containsKey(product.getId())) {
            System.out.println("Product already exists: " + product.getId());
            return;
        }
        inventory.put(product.getId(), product);
        addActivity("Added " + product.getName() + " with stock " + product.getStock());
    }

    public static void updateStock(String sku, int newStock) {
        Product product = inventory.get(sku);
        if (product == null) {
            System.out.println("Product not found: " + sku);
            return;
        }
        if (newStock < 0) {
            System.out.println("Invalid stock value");
            return;
        }
        int oldStock = product.getStock();
        product.setStock(newStock);
        addActivity(product.getName() + " stock updated from " + oldStock + " to " + newStock);
    }

    public static void removeProduct(String sku) {
        Product product = inventory.remove(sku);
        if (product != null) {
            addActivity("Removed " + product.getName());
        } else {
            System.out.println("Product not found: " + sku);
        }
    }

    public static void displayInventory() {
        for (Product product : inventory.values()) {
            System.out.println(product);
        }
    }

    public static void displayLowStock() {
        System.out.println("\nLOW STOCK PRODUCTS");
        for (Product product : inventory.values()) {
            if (product.getStock() <= product.getReorderLevel()) {
                System.out.println(product);
            }
        }
    }

    public static void addActivity(String activity) {
        if (activityLog.size() == 10) {
            activityLog.removeFirst();
        }
        activityLog.addLast(activity);
    }

    public static void displayActivity() {
        System.out.println("\nRECENT STOCK ACTIVITIES");
        for (String activity : activityLog) {
            System.out.println(activity);
        }
    }

    public static void main(String[] args) {
        System.out.println("ADDING PRODUCTS");

        addProduct(new Product("P101", "Keyboard", "Electronics", 25, 10));
        addProduct(new Product("P102", "Mouse", "Electronics", 5, 10));
        addProduct(new Product("P103", "Notebook", "Stationery", 50, 20));
        addProduct(new Product("P104", "Pen", "Stationery", 8, 15));
        addProduct(new Product("P105", "Monitor", "Electronics", 30, 10));
        addProduct(new Product("P106", "Pencil", "Stationery", 40, 15));

        System.out.println("\nCURRENT INVENTORY");
        displayInventory();

        System.out.println("\nUPDATING STOCK");
        updateStock("P101", 5);
        updateStock("P103", 45);
        updateStock("P105", 20);

        System.out.println("\nREMOVING PRODUCT");
        removeProduct("P106");
        System.out.println("\nUPDATED INVENTORY");
        displayInventory();
        displayLowStock();

        ArrayList<Product> productList = new ArrayList<>(inventory.values());
        Collections.sort(productList);
        System.out.println("\nPRODUCTS SORTED USING COMPARABLE");
        for (Product product : productList) {
            System.out.println(product);
        }

        ProductComparator comparator = new ProductComparator();
        Collections.sort(productList, comparator);
        System.out.println("\nPRODUCTS SORTED USING COMPARATOR");
        for (Product product : productList) {
            System.out.println(product);
        }

        displayActivity();

        System.out.println("\nGENERIC REPOSITORY");

        Repository<Product> productRepository = new Repository<>();
        productRepository.add(new Product("P201", "Laptop", "Electronics", 15, 5));
        productRepository.add(new Product("P202", "Table", "Furniture", 10, 5));
        System.out.println("\nPRODUCT REPOSITORY");
        productRepository.displayAll();
        System.out.println("Searching P201: " + productRepository.find("P201"));

        Repository<Supplier> supplierRepository = new Repository<>();

        supplierRepository.add(new Supplier("S101", "ABC Suppliers"));
        supplierRepository.add(new Supplier("S102", "XYZ Distributors"));
        System.out.println("\nSUPPLIER REPOSITORY");
        supplierRepository.displayAll();
        System.out.println("Searching S102: " + supplierRepository.find("S102"));

        System.out.println("\nINTEGER CACHE DEMONSTRATION");
        Integer a = 100;
        Integer b = 100;

        Integer c = 200;
        Integer d = 200;

        System.out.println("100 == 100 : " + (a == b));
        System.out.println("200 == 200 : " + (c == d));

        System.out.println("100 equals 100 : " + a.equals(b));
        System.out.println("200 equals 200 : " + c.equals(d));
    }
}

