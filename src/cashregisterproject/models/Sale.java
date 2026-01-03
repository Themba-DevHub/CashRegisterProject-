package cashregisterproject.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Represents a completed sale transaction.
 */
public class Sale implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private LocalDateTime timestamp;
    private List<SaleItem> items;
    private double totalAmount;
    private double amountPaid;
    private double changeGiven;

    public Sale(String id, List<SaleItem> items, double totalAmount, double amountPaid, double changeGiven) {
        this.id = id;
        this.timestamp = LocalDateTime.now();
        this.items = items;
        this.totalAmount = totalAmount;
        this.amountPaid = amountPaid;
        this.changeGiven = changeGiven;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }

    public List<SaleItem> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public double getChangeGiven() {
        return changeGiven;
    }
}
