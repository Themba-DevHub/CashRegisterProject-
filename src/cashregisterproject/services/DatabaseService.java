package cashregisterproject.services;

import cashregisterproject.models.Product;
import cashregisterproject.models.Sale;
import cashregisterproject.utils.Constants;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles data persistence for products and sales.
 * Uses binary serialization for simplicity and reliability in this standalone app.
 */
public class DatabaseService {
    
    private static DatabaseService instance;
    private List<Product> products;
    private List<Sale> sales;

    private DatabaseService() {
        products = new ArrayList<>();
        sales = new ArrayList<>();
        loadProducts();
        loadSales();
        
        // Seed default products if empty
        if (products.isEmpty()) {
            seedDefaultProducts();
        }
    }

    public static synchronized DatabaseService getInstance() {
        if (instance == null) {
            instance = new DatabaseService();
        }
        return instance;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addSale(Sale sale) {
        sales.add(sale);
        saveSales();
    }
    
    public List<Sale> getSales() {
        return sales;
    }

    private void seedDefaultProducts() {
        products.add(new Product("Small Chips", 15.00, "Chips"));
        products.add(new Product("Medium Chips", 20.00, "Chips"));
        products.add(new Product("Large Chips", 25.00, "Chips"));
        products.add(new Product("Hake", 45.00, "Fish"));
        products.add(new Product("Snoek", 40.00, "Fish"));
        products.add(new Product("Cool Drink", 10.00, "Beverage"));
        products.add(new Product("Roll", 2.50, "Extra"));
        saveProducts();
    }

    @SuppressWarnings("unchecked")
    private void loadProducts() {
        File file = new File(Constants.PRODUCTS_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                products = (List<Product>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading products: " + e.getMessage());
            }
        }
    }

    private void saveProducts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(Constants.PRODUCTS_FILE))) {
            oos.writeObject(products);
        } catch (IOException e) {
            System.err.println("Error saving products: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadSales() {
        File file = new File(Constants.SALES_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                sales = (List<Sale>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading sales: " + e.getMessage());
            }
        }
    }

    private void saveSales() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(Constants.SALES_FILE))) {
            oos.writeObject(sales);
        } catch (IOException e) {
            System.err.println("Error saving sales: " + e.getMessage());
        }
    }
}
