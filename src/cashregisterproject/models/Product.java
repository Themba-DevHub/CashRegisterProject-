package cashregisterproject.models;

import java.io.Serializable;

/**
 * Represents a product in the store.
 */
public class Product implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private double price;
    private String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " (R" + String.format("%.2f", price) + ")";
    }
}
