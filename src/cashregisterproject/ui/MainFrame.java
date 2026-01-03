package cashregisterproject.ui;

import cashregisterproject.models.Cart;
import cashregisterproject.models.Product;
import cashregisterproject.models.Sale;
import cashregisterproject.models.SaleItem;
import cashregisterproject.services.DatabaseService;
import cashregisterproject.utils.Constants;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {

    private final DatabaseService dbService;
    private final Cart cart;
    private DefaultTableModel cartTableModel;
    private JLabel lblTotalAmount;
    private JTextField txtAmountPaid;
    private JTextArea txtReceipt;
    
    // UI Colors
    private final Color PRIMARY_COLOR = new Color(41, 128, 185); // Nice Blue
    private final Color ACCENT_COLOR = new Color(236, 240, 241); // Light Gray
    private final Color TEXT_COLOR = new Color(44, 62, 80); // Dark Blue-Gray

    public MainFrame() {
        dbService = DatabaseService.getInstance();
        cart = new Cart();

        setTitle(Constants.APP_TITLE);
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Header ---
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        JLabel titleLabel = new JLabel(Constants.APP_TITLE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // --- Main Content ---
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPanel.setBackground(ACCENT_COLOR);

        // Left Side: Product Selection
        JPanel productSelectionPanel = new JPanel(new BorderLayout());
        productSelectionPanel.setBorder(BorderFactory.createTitledBorder("Menu"));
        productSelectionPanel.setBackground(Color.WHITE);
        
        JPanel menuGrid = new JPanel(new GridLayout(0, 2, 10, 10)); // 2 columns of products
        menuGrid.setBackground(Color.WHITE);
        menuGrid.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        List<Product> products = dbService.getProducts();
        for (Product p : products) {
            JButton btnProd = createProductButton(p);
            menuGrid.add(btnProd);
        }
        
        JScrollPane menuScroll = new JScrollPane(menuGrid);
        menuScroll.setBorder(null);
        productSelectionPanel.add(menuScroll, BorderLayout.CENTER);
        
        contentPanel.add(productSelectionPanel);

        // Right Side: Cart & Checkout
        JPanel checkoutPanel = new JPanel(new BorderLayout());
        checkoutPanel.setBorder(BorderFactory.createTitledBorder("Current Order"));
        checkoutPanel.setBackground(Color.WHITE);

        // Cart Table
        String[] columnNames = {"Item", "Qty", "Price", "Subtotal"};
        cartTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable cartTable = new JTable(cartTableModel);
        cartTable.setRowHeight(25);
        cartTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cartTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        JScrollPane tableScroll = new JScrollPane(cartTable);
        checkoutPanel.add(tableScroll, BorderLayout.CENTER);

        // Totals & Actions
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        bottomPanel.setBackground(new Color(245, 245, 245));

        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalPanel.setBackground(new Color(245, 245, 245));
        JLabel lblTotalText = new JLabel("Total: ");
        lblTotalText.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTotalAmount = new JLabel("R0.00");
        lblTotalAmount.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTotalAmount.setForeground(new Color(192, 57, 43)); // Red for money
        totalPanel.add(lblTotalText);
        totalPanel.add(lblTotalAmount);

        JPanel paymentPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        paymentPanel.setBackground(new Color(245, 245, 245));
        JLabel lblPay = new JLabel("Amount Paid: R");
        lblPay.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtAmountPaid = new JTextField(10);
        txtAmountPaid.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        paymentPanel.add(lblPay);
        paymentPanel.add(txtAmountPaid);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(new Color(245, 245, 245));
        
        JButton btnClear = new JButton("Clear");
        styleButton(btnClear, new Color(149, 165, 166));
        btnClear.addActionListener(e -> clearCart());
        
        JButton btnHistory = new JButton("History");
        styleButton(btnHistory, new Color(52, 152, 219));
        btnHistory.addActionListener(e -> showHistory());

        JButton btnCheckout = new JButton("Checkout");
        styleButton(btnCheckout, new Color(39, 174, 96));
        btnCheckout.setPreferredSize(new Dimension(150, 40));
        btnCheckout.addActionListener(e -> processCheckout());

        buttonPanel.add(btnHistory);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnCheckout);

        bottomPanel.add(totalPanel);
        bottomPanel.add(paymentPanel);
        bottomPanel.add(Box.createVerticalStrut(10));
        bottomPanel.add(buttonPanel);

        checkoutPanel.add(bottomPanel, BorderLayout.SOUTH);
        contentPanel.add(checkoutPanel);

        add(contentPanel, BorderLayout.CENTER);
    }

    private JButton createProductButton(Product p) {
        JButton btn = new JButton("<html><center><b>" + p.getName() + "</b><br>" 
                + Constants.CURRENCY_SYMBOL + String.format("%.2f", p.getPrice()) + "</center></html>");
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(236, 240, 241));
        btn.setPreferredSize(new Dimension(100, 80));
        
        btn.addActionListener(e -> {
            String qtyStr = JOptionPane.showInputDialog(this, "Enter quantity for " + p.getName() + ":", "1");
            if (qtyStr != null && !qtyStr.isEmpty()) {
                try {
                    int qty = Integer.parseInt(qtyStr);
                    if (qty > 0) {
                        cart.addItem(p, qty);
                        refreshCartTable();
                    } else {
                        JOptionPane.showMessageDialog(this, "Quantity must be positive.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid quantity.");
                }
            }
        });
        return btn;
    }

    private void refreshCartTable() {
        cartTableModel.setRowCount(0);
        for (SaleItem item : cart.getItems()) {
            cartTableModel.addRow(new Object[]{
                item.getProduct().getName(),
                item.getQuantity(),
                Constants.CURRENCY_SYMBOL + String.format("%.2f", item.getProduct().getPrice()),
                Constants.CURRENCY_SYMBOL + String.format("%.2f", item.getSubTotal())
            });
        }
        lblTotalAmount.setText(Constants.CURRENCY_SYMBOL + String.format("%.2f", cart.getTotal()));
    }

    private void clearCart() {
        cart.clear();
        refreshCartTable();
        txtAmountPaid.setText("");
    }

    private void processCheckout() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty!", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double amountPaid = Double.parseDouble(txtAmountPaid.getText());
            double total = cart.getTotal();

            if (amountPaid < total) {
                JOptionPane.showMessageDialog(this, "Insufficient payment. You need " 
                        + Constants.CURRENCY_SYMBOL + String.format("%.2f", (total - amountPaid)) + " more.", 
                        "Payment Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double change = amountPaid - total;

            // Create Sale Record
            Sale sale = new Sale(UUID.randomUUID().toString(), 
                    cart.getItems(), total, amountPaid, change);
            dbService.addSale(sale);

            // Show Receipt
            String receipt = buildReceipt(sale);
            JOptionPane.showMessageDialog(this, new JScrollPane(new JTextArea(receipt, 15, 30)), "Receipt", JOptionPane.INFORMATION_MESSAGE);

            // Reset
            clearCart();
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount paid.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private String buildReceipt(Sale sale) {
        StringBuilder sb = new StringBuilder();
        sb.append("----- FISH & CHIPS TUCK SHOP -----\n");
        sb.append("Date: ").append(sale.getFormattedTimestamp()).append("\n\n");
        sb.append(String.format("%-15s %5s %10s\n", "Item", "Qty", "Price"));
        sb.append("----------------------------------\n");
        for (SaleItem item : sale.getItems()) {
            sb.append(String.format("%-15s %5d %10.2f\n", 
                    item.getProduct().getName(), 
                    item.getQuantity(), 
                    item.getSubTotal()));
        }
        sb.append("----------------------------------\n");
        sb.append(String.format("TOTAL:           %10.2f\n", sale.getTotalAmount()));
        sb.append(String.format("PAID:            %10.2f\n", sale.getAmountPaid()));
        sb.append(String.format("CHANGE:          %10.2f\n", sale.getChangeGiven()));
        sb.append("\nThank you for your support!\n");
        return sb.toString();
    }
    
    private void showHistory() {
        List<Sale> history = dbService.getSales();
        if(history.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No sales history found.");
            return;
        }
        
        StringBuilder sb = new StringBuilder();
        double grandTotal = 0;
        for(Sale s : history) {
            sb.append(s.getFormattedTimestamp()).append(" - Total: ")
              .append(Constants.CURRENCY_SYMBOL).append(String.format("%.2f", s.getTotalAmount()))
              .append("\n");
            grandTotal += s.getTotalAmount();
        }
        sb.append("\n----------------------------------\n");
        sb.append("Grand Total Sales: ").append(Constants.CURRENCY_SYMBOL).append(String.format("%.2f", grandTotal));
        
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Sales History", JOptionPane.INFORMATION_MESSAGE);
    }

    private void styleButton(JButton btn, Color bgColor) {
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
    }
}
