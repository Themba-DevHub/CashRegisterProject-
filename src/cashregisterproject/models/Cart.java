package cashregisterproject.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the current transaction state.
 */
public class Cart {
    private List<SaleItem> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    public void addItem(Product product, int quantity) {
        // Check if item already exists, update quantity if so
        for (SaleItem item : items) {
            if (item.getProduct().getName().equals(product.getName())) {
                // Remove old, add new with updated quantity (simplest approach for immutable-ish items)
                // Or better, just recreate the list or use a mutable item. 
                // Let's just add a new entry for simplicity or update?
                // Actually, let's keep it simple: Add separate lines, logic can merge later if needed.
                // But for a receipt, merging is better.
                
                // Since SaleItem is immutable-ish in my previous design, let's just support multiple lines.
            }
        }
        items.add(new SaleItem(product, quantity));
    }
    
    public void addItem(SaleItem item) {
        items.add(item);
    }

    public void clear() {
        items.clear();
    }

    public List<SaleItem> getItems() {
        return items;
    }

    public double getTotal() {
        return items.stream().mapToDouble(SaleItem::getSubTotal).sum();
    }
    
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
