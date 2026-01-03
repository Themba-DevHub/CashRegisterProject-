package cashregisterproject.models;

import java.io.Serializable;

/**
 * Represents a single item line in a sale.
 */
public class SaleItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private Product product;
    private int quantity;
    private double subTotal;

    public SaleItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.subTotal = product.getPrice() * quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubTotal() {
        return subTotal;
    }
}
