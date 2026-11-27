
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// Product Class
class Product {
    private String name;
    private double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

// Main Application
public class OnlineShoppingCart extends JFrame {

    JComboBox<String> productBox;
    JTextField quantityField;
    JTable table;
    DefaultTableModel model;
    JLabel totalLabel;

    double total = 0;

    String[] products = {
        "Laptop - 50000",
        "Mobile - 20000",
        "Headphones - 1500",
        "Keyboard - 1000",
        "Mouse - 500"
    };

    Product[] items = {
        new Product("Laptop", 50000),
        new Product("Mobile", 20000),
        new Product("Headphones", 1500),
        new Product("Keyboard", 1000),
        new Product("Mouse", 500)
    };

    OnlineShoppingCart() {

        setTitle("Online Shopping Cart");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
            "ONLINE SHOPPING CART",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        // Product Selection Panel
        JPanel panel = new JPanel();

        productBox = new JComboBox<>(products);
        quantityField = new JTextField(5);

        JButton addButton = new JButton("Add to Cart");

        panel.add(new JLabel("Product:"));
        panel.add(productBox);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);
        panel.add(addButton);

        // Shopping Cart Table
        String[] columns = {
            "Product", "Price", "Quantity", "Total"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();

        JButton removeButton = new JButton("Remove");
        JButton billButton = new JButton("Generate Bill");

        totalLabel = new JLabel("Total: Rs. 0");

        bottomPanel.add(removeButton);
        bottomPanel.add(totalLabel);
        bottomPanel.add(billButton);

        // Adding Components
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(panel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Add to Cart Button
        addButton.addActionListener(e -> {
            try {
                int index = productBox.getSelectedIndex();
                int quantity = Integer.parseInt(
                    quantityField.getText()
                );

                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(
                        this, "Enter valid quantity!"
                    );
                    return;
                }

                Product p = items[index];
                double amount = p.getPrice() * quantity;

                model.addRow(new Object[]{
                    p.getName(),
                    p.getPrice(),
                    quantity,
                    amount
                });

                total += amount;

                totalLabel.setText("Total: Rs. " + total);
                quantityField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Please enter a valid quantity!"
                );
            }
        });

        // Remove Button
        removeButton.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row >= 0) {
                total -= (double) model.getValueAt(row, 3);
                model.removeRow(row);

                totalLabel.setText("Total: Rs. " + total);
            } else {
                JOptionPane.showMessageDialog(
                    this, "Select a product to remove!"
                );
            }
        });

        // Generate Bill Button
        billButton.addActionListener(e -> {
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(
                    this, "Your cart is empty!"
                );
                return;
            }

            JOptionPane.showMessageDialog(
                this,
                "       FINAL BILL\n\n" +
                "Total Amount: Rs. " + total +
                "\n\nThank You For Shopping!"
            );
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new OnlineShoppingCart();
    }
}
